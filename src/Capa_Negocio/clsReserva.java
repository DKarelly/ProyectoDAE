/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Capa_Negocio;

import Capa_Datos.clsJDBC;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.time.LocalDate;
import java.time.LocalTime;
import javax.swing.JTable;

/**
 *
 * @author
 */
public class clsReserva {

    clsJDBC objConectar = new clsJDBC();
    String strSQL;
    ResultSet rs = null;
    Connection con = null;
    Statement sent;

    // Generar ID automático si no usas SERIAL directamente desde BD (opcional)
    public int generarCorrelativo() throws Exception {
        strSQL = "SELECT COALESCE(MAX(idReserva), 0) + 1 AS codigo FROM RESERVA";
        try {
            rs = objConectar.ConsultarBD(strSQL);
            if (rs.next()) {
                return rs.getInt("codigo");
            }
        } catch (Exception e) {
            throw new Exception("Error generando ID de reserva: " + e.getMessage());
        }
        return 0;
    }

    // Insertar la reserva general
    public void registrarReserva(int idCliente, int idEmpleado, String medioReserva, String fecha, String hora)
            throws Exception {
        try {
            objConectar.conectar();
            con = objConectar.getCon();
            con.setAutoCommit(false); // Iniciar transacción
            sent = con.createStatement();

            // Insertar la reserva
            strSQL = "INSERT INTO RESERVA (idCliente, idEmpleado, estado, fechaRegistro, horaRegistro, medioReserva) "
                    + "VALUES (" + idCliente + ", " + idEmpleado + ", true, '" + fecha + "', '" + hora + "', '" + medioReserva + "')";

            sent.executeUpdate(strSQL, Statement.RETURN_GENERATED_KEYS);

            // Obtener el idReserva generado (para usar en detalle)
            rs = sent.getGeneratedKeys();
            int idReservaGenerado = -1;
            if (rs.next()) {
                idReservaGenerado = rs.getInt(1);
            }

            // Aquí iría el siguiente paso: insertar habitaciones (detalle reserva)
            // Eso lo haremos en el siguiente método separado.
            con.commit(); // Confirmar todo
        } catch (Exception e) {
            con.rollback();
            throw new Exception("Error al registrar reserva: " + e.getMessage());
        } finally {
            objConectar.desconectar();
        }
    }

    public void registrarDetalleReserva(int idReserva, JTable tablaHabitaciones) throws Exception {
        try {
            objConectar.conectar();
            con = objConectar.getCon();
            con.setAutoCommit(false);
            sent = con.createStatement();

            int filas = tablaHabitaciones.getRowCount();

            for (int i = 0; i < filas; i++) {
                int idHabitacion = Integer.parseInt(tablaHabitaciones.getValueAt(i, 0).toString());
                String fecha = tablaHabitaciones.getValueAt(i, 2).toString(); // Formato: yyyy-MM-dd
                String hora = tablaHabitaciones.getValueAt(i, 3).toString();  // Formato: HH:mm

                // Obtener el precio desde la base de datos usando el tipo de habitación
                int idTipoHabitacion = obtenerTipoHabitacion(idHabitacion);
                double precio = obtenerPrecioTipoHabitacion(idTipoHabitacion);

                strSQL = "INSERT INTO DETALLE_RESERVA (idHabitacion, idReserva, fechaReserva, horaReserva, precioPorReserva) "
                        + "VALUES (" + idHabitacion + ", " + idReserva + ", '" + fecha + "', '" + hora + "', " + precio + ")";
                sent.executeUpdate(strSQL);
            }

            con.commit();
        } catch (Exception e) {
            con.rollback();
            throw new Exception("Error al registrar el detalle de la reserva: " + e.getMessage());
        } finally {
            objConectar.desconectar();
        }
    }

    public int obtenerTipoHabitacion(int idHabitacion) throws Exception {
        strSQL = "SELECT idTipoHabitacion FROM HABITACION WHERE idHabitacion = " + idHabitacion;
        rs = objConectar.ConsultarBD(strSQL);
        if (rs.next()) {
            return rs.getInt("idTipoHabitacion");
        } else {
            throw new Exception("No se encontró la habitación con ID " + idHabitacion);
        }
    }

    public double obtenerPrecioTipoHabitacion(int idTipoHab) throws Exception {
        strSQL = "SELECT precioTipoHab FROM TIPO_HABITACION WHERE idTipoHabitacion = " + idTipoHab;
        rs = objConectar.ConsultarBD(strSQL);
        if (rs.next()) {
            return rs.getDouble("precioTipoHab");
        } else {
            throw new Exception("No se encontró el tipo de habitación con ID " + idTipoHab);
        }
    }

    public int obtenerUltimoIdReserva() throws Exception {
        strSQL = "SELECT MAX(idReserva) AS ultimo FROM RESERVA";
        rs = objConectar.ConsultarBD(strSQL);
        if (rs.next()) {
            return rs.getInt("ultimo");
        } else {
            throw new Exception("No se pudo obtener el ID de la última reserva");
        }
    }

    public ResultSet listarReservas() throws Exception {
        strSQL = "SELECT "
                + "r.idReserva, "
                + "c.nombreCliente || ' ' || c.apePaterno || ' ' || c.apeMaterno AS Cliente, "
                + "d.fechaReserva, "
                + "d.horaReserva, "
                + "d.precioPorReserva "
                + "FROM DETALLE_RESERVA d "
                + "JOIN RESERVA r ON d.idReserva = r.idReserva "
                + "JOIN CLIENTE c ON r.idCliente = c.idCliente "
                + "ORDER BY d.fechaReserva, d.horaReserva";

        try {
            rs = objConectar.ConsultarBD(strSQL);
            return rs;
        } catch (Exception e) {
            throw new Exception("Error al listar reservas --> " + e.getMessage());
        }
    }

    public ResultSet listarReservasPorCliente(int idCliente) throws Exception {
        strSQL = "SELECT "
                + "r.idReserva, "
                + "c.nombreCliente || ' ' || c.apePaterno || ' ' || c.apeMaterno AS Cliente, "
                + "d.fechaReserva, "
                + "d.horaReserva, "
                + "d.precioPorReserva "
                + "FROM DETALLE_RESERVA d "
                + "JOIN RESERVA r ON d.idReserva = r.idReserva "
                + "JOIN CLIENTE c ON r.idCliente = c.idCliente "
                + "WHERE r.idCliente = " + idCliente + " "
                + "ORDER BY d.fechaReserva, d.horaReserva";

        try {
            rs = objConectar.ConsultarBD(strSQL);
            return rs;
        } catch (Exception e) {
            throw new Exception("Error al listar reservas por cliente --> " + e.getMessage());
        }
    }

    public int obtenerIdHabitacionPorReserva(int idReserva) throws Exception {
        strSQL = "SELECT idHabitacion FROM DETALLE_RESERVA WHERE idReserva = " + idReserva;
        rs = objConectar.ConsultarBD(strSQL);
        if (rs.next()) {
            return rs.getInt("idHabitacion");
        } else {
            throw new Exception("No se encontró la habitación asociada a la reserva con ID " + idReserva);
        }
    }

    public void registrarCheckIn(int idEmpleado, int idHabitacion, int idReserva, java.sql.Date fechaLlegada, java.sql.Time horaLlegada) throws Exception {
        try {
            objConectar.conectar();
            con = objConectar.getCon();
            con.setAutoCommit(false);
            sent = con.createStatement();

            strSQL = "INSERT INTO \"CHECK-IN\" (idEmpleado, idHabitacion, idReserva, fechaLlegada, horaLlegada) "
                    + "VALUES (" + idEmpleado + ", " + idHabitacion + ", " + idReserva + ", '" + fechaLlegada + "', '" + horaLlegada + "')";

            sent.executeUpdate(strSQL);
            con.commit();
        } catch (Exception e) {
            con.rollback();
            throw new Exception("Error al registrar el Check-In: " + e.getMessage());
        } finally {
            objConectar.desconectar();
        }
    }

    public int obtenerIdCheckInPorReserva(int idReserva) throws Exception {
        strSQL = "SELECT idCheckIn FROM \"CHECK-IN\" WHERE idReserva = " + idReserva;
        rs = objConectar.ConsultarBD(strSQL);
        if (rs.next()) {
            return rs.getInt("idCheckIn");
        } else {
            throw new Exception("No se encontró Check-In asociado a la reserva con ID " + idReserva);
        }
    }

    public void registrarCheckOut(int idCheckIn, int idEmpleado, java.sql.Date fechaSalida, java.sql.Time horaSalida) throws Exception {
        try {
            objConectar.conectar();
            con = objConectar.getCon();
            con.setAutoCommit(false);
            sent = con.createStatement();

            strSQL = "INSERT INTO \"CHECK-OUT\" (idCheckIn, idEmpleado, fechaSalida, horaSalida) "
                    + "VALUES (" + idCheckIn + ", " + idEmpleado + ", '" + fechaSalida + "', '" + horaSalida + "')";

            sent.executeUpdate(strSQL);
            con.commit();
        } catch (Exception e) {
            con.rollback();
            throw new Exception("Error al registrar el Check-Out: " + e.getMessage());
        } finally {
            objConectar.desconectar();
        }
    }

    public ResultSet filtrarChecksIn(String dni) throws Exception {
        // IMPORTANTE: escapamos comillas simples para evitar errores básicos
        dni = dni.replace("'", "''");

        strSQL = "SELECT "
                + "ci.idcheckin, "
                + "cl.dni, "
                + "cl.nombrecliente || ' ' || cl.apepaterno || ' ' || cl.apematerno AS nombre_completo, "
                + "ha.idhabitacion, "
                + "th.nombretipohab, "
                + "ci.fechallegada, "
                + "ci.horallegada "
                + "FROM \"CHECK-IN\" ci "
                + "JOIN reserva r ON ci.idreserva = r.idreserva "
                + "JOIN cliente cl ON r.idcliente = cl.idcliente "
                + "JOIN habitacion ha ON ci.idhabitacion = ha.idhabitacion "
                + "JOIN tipo_habitacion th ON ha.idtipohabitacion = th.idtipohabitacion "
                + "LEFT JOIN \"CHECK-OUT\" co ON co.idcheckin = ci.idcheckin "
                + "WHERE cl.dni ILIKE '%" + dni + "%' "
                + "AND co.idcheckin IS NULL "
                + "ORDER BY ci.fechallegada DESC, ci.horallegada DESC";

        try {
            rs = objConectar.ConsultarBD(strSQL);
            return rs;
        } catch (Exception e) {
            throw new Exception("Error al filtrar checks-in --> " + e.getMessage());
        }
    }

    public ResultSet listarReservasPorDocumento(String nroDoc) throws Exception {
        strSQL = "SELECT "
                + "r.idReserva, "
                + "c.nombreCliente || ' ' || c.apePaterno || ' ' || c.apeMaterno AS Cliente, "
                + "d.fechaReserva, "
                + "d.horaReserva, "
                + "d.precioPorReserva "
                + "FROM DETALLE_RESERVA d "
                + "JOIN RESERVA r ON d.idReserva = r.idReserva "
                + "JOIN CLIENTE c ON r.idCliente = c.idCliente "
                + "WHERE c.dni = '" + nroDoc + "' OR c.ruc = '" + nroDoc + "' "
                + "ORDER BY d.fechaReserva, d.horaReserva";

        try {
            rs = objConectar.ConsultarBD(strSQL);
            return rs;
        } catch (Exception e) {
            throw new Exception("Error al listar reservas por documento --> " + e.getMessage());
        }
    }

    public ResultSet obtenerFechaHoraReserva(int idReserva) throws Exception {
        String sql = "SELECT fechaReserva, horaReserva FROM DETALLE_RESERVA WHERE idReserva = " + idReserva + " LIMIT 1";
        try {
            rs = objConectar.ConsultarBD(sql);
            return rs;
        } catch (Exception e) {
            throw new Exception("Error al obtener fecha y hora de la reserva: " + e.getMessage());
        }
    }

    public boolean existeCheckInParaReserva(int idReserva) throws Exception {
        String sql = "SELECT 1 FROM \"CHECK-IN\" WHERE idReserva = " + idReserva + " LIMIT 1";
        ResultSet rs = null;

        try {
            rs = objConectar.ConsultarBD(sql);
            return rs.next(); // true si existe
        } catch (Exception e) {
            throw new Exception("Error al verificar Check-In: " + e.getMessage());
        }
    }

    public int obtenerIdHabitacionPorReservita(int idReserva) throws Exception {
        String sql = "SELECT idHabitacion FROM DETALLE_RESERVA WHERE idReserva = " + idReserva + " LIMIT 1";
        try {
            ResultSet rs = objConectar.ConsultarBD(sql);
            if (rs.next()) {
                return rs.getInt("idHabitacion");
            } else {
                throw new Exception("No se encontró habitación asociada a la reserva");
            }
        } catch (Exception e) {
            throw new Exception("Error al obtener habitación: " + e.getMessage());
        }
    }

    public ResultSet obtenerFechaHoraCheckIn(int idReserva) throws Exception {
        String sql = "SELECT fechaLlegada, horaLlegada FROM \"CHECK-IN\" WHERE idReserva = " + idReserva + " LIMIT 1";
        try {
            return objConectar.ConsultarBD(sql);
        } catch (Exception e) {
            throw new Exception("Error al obtener fecha/hora del Check-In: " + e.getMessage());
        }
    }

    public boolean existeCheckOutParaReserva(int idReserva) throws Exception {
        String sql = """
        SELECT 1
        FROM "CHECK-OUT" co
        JOIN "CHECK-IN" ci ON ci.idCheckIn = co.idCheckIn
        WHERE ci.idReserva = """ + idReserva + " LIMIT 1";

        ResultSet rs = objConectar.ConsultarBD(sql);
        return rs.next();
    }

}
