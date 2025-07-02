//
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Capa_Negocio;

import Capa_Datos.clsJDBC;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

/**
 *
 * @author User
 */
public class clsHabitacion {

    clsJDBC objConectar = new clsJDBC();
    String strSQL;
    ResultSet rs = null;
    Connection con = null;
    Statement sent;

    public ResultSet listarHabitacion() throws Exception {
        strSQL = "SELECT HA.idhabitacion, TH.nombretipohab, HA.estadohabitacion "
                + "FROM habitacion HA "
                + "INNER JOIN tipo_habitacion TH ON TH.idtipohabitacion = HA.idtipohabitacion";
        try {
            rs = objConectar.ConsultarBD(strSQL);
            return rs;
        } catch (Exception e) {
            throw new Exception("Error a listar las habitaciones -> cls " + e.getMessage());
        }
    }

    public int generarCodigoHabitacion() throws Exception {
        strSQL = "SELECT COALESCE (max (idhabitacion), 0) +1 as codigo from habitacion";
        try {
            rs = objConectar.ConsultarBD(strSQL);
            while (rs.next()) {
                return rs.getInt("codigo");
            }
        } catch (Exception e) {
            throw new Exception("Error al generar código de la tabitacion " + e.getMessage());
        }
        return 0;
    }

    public int registrar(Integer idHab, Integer idTip, String est) throws Exception {
        strSQL = "INSERT INTO habitacion VALUES (" + idHab + ", " + idTip + ", '" + est + "');";
        try {
            int rp = objConectar.ejecutarBD(strSQL);
            return rp;
        } catch (Exception e) {
            throw new Exception("Error al registrar habitacion cls " + e.getMessage());
        }
    }

    //Esto debería ir en clsTipoHabitacion
    public int obtenerId(String valor) throws Exception {
        strSQL = "SELECT idtipohabitacion FROM tipo_habitacion WHERE nombretipohab='" + valor + "'";
        try {
            rs = objConectar.ConsultarBD(strSQL);
            if (rs.next()) {
                return rs.getInt("idtipohabitacion");
            }
        } catch (Exception e) {
            throw new Exception("Error al obtener el ID del tipo de habitacion cls: " + e.getMessage());
        }
        return 0;
    }

    public ResultSet buscarHabitacion(Integer cod) throws Exception {
        strSQL = "select HA.* , TH.nombretipohab "
                + "FROM habitacion HA "
                + "INNER JOIN tipo_habitacion TH ON TH.idtipohabitacion = HA.idtipohabitacion "
                + "WHERE HA.idhabitacion=" + cod;
        try {
            rs = objConectar.ConsultarBD(strSQL);
            return rs;
        } catch (Exception e) {
            throw new Exception(": Error al buscar habitacion. cls " + e.getMessage());
        }
    }

    public int modificar(Integer idHat, Integer idTipHab, String est) throws Exception {
        strSQL = "UPDATE habitacion SET "
                + "idtipohabitacion= " + idTipHab + ", "
                + "estadohabitacion = '" + est + "', "
                + "WHERE idhabitacion = " + idHat;
        try {
            int rp = objConectar.ejecutarBD(strSQL);
            return rp;
        } catch (Exception e) {
            throw new Exception("Error al modificar habitacion cls " + e.getMessage());
        }
    }

    public ResultSet listarHabitacion2() throws Exception {
        strSQL = "SELECT HA.idHabitacion, "
                + "TH.nombreTipoHab, "
                + "TH.descripcionTipoHab, "
                + "TH.precioTipoHab, "
                + "HA.estadoHabitacion "
                + "FROM HABITACION HA "
                + "INNER JOIN TIPO_HABITACION TH ON HA.idTipoHabitacion = TH.idTipoHabitacion";

        try {
            rs = objConectar.ConsultarBD(strSQL); // ← asegúrate que el método se llama "consultar", no "ConsultarBD"
            return rs;
        } catch (Exception e) {
            throw new Exception("Error al listar las habitaciones -> " + e.getMessage());
        }
    }

    public ResultSet filtrarHabitacionesPorNombre(String texto) throws Exception {
        strSQL = "SELECT HA.idHabitacion, TH.nombreTipoHab, TH.descripcionTipoHab, TH.precioTipoHab, HA.estadoHabitacion "
                + "FROM HABITACION HA "
                + "INNER JOIN TIPO_HABITACION TH ON HA.idTipoHabitacion = TH.idTipoHabitacion "
                + "WHERE LOWER(TH.nombreTipoHab) LIKE LOWER('%" + texto + "%')";

        try {
            return objConectar.ConsultarBD(strSQL); // cambia por consultar() si ese es tu método real
        } catch (Exception e) {
            throw new Exception("Error al filtrar habitaciones: " + e.getMessage());
        }
    }

    public void actualizarEstadoHabitacion(int idHabitacion, String nuevoEstado) throws Exception {
        strSQL = "UPDATE HABITACION SET estadoHabitacion = '" + nuevoEstado + "' WHERE idHabitacion = " + idHabitacion;
        try {
            objConectar.ejecutarBD(strSQL);
        } catch (Exception e) {
            throw new Exception("Error al actualizar estado de la habitación: " + e.getMessage());
        }
    }


    /*
    public int eliminar(Integer cod) throws Exception {
        Integer cant = 0;
        int resultado = 0;
        try {
            rs = buscarHabitacion(cod);
            if (!rs.next()) {
                resultado = 0;
                return resultado;
            }
            
            //CONTAR LOS PRODUCTOS Y CUENTA LAS CATEGORIAS QUE ENCUENTRA
            strSQL = "select count (*) as total from habitacion where idhabitacion=" + cod;
            objConectar.conectar();
            con = objConectar.getCon();

            con.setAutoCommit(false);
            sent = con.createStatement();
            rs = sent.executeQuery(strSQL);
            while (rs.next()) {
                cant = rs.getInt("total");

                if (cant > 0) { //Se le da de BAJA A LOS PRODUCTOS
                    strSQL = "update habitacion set vigenciaTipoHab=false where idhabitacion=" + cod;
                    sent.executeUpdate(strSQL);

                } else {
                    //SI NO HAY PRODUCTOS
                    strSQL = "delete from habitacion where idhabitacion= " + cod;
                    sent.executeUpdate(strSQL);
                }
                con.commit();
                resultado = 1;
                return resultado;
            }
        } catch (Exception e) {
            //Devolver si falla
            con.rollback();
            throw new Exception("Error al eliminar habitacion cls --> " + e.getMessage());
        } finally {
            objConectar.desconectar();
        }
        return resultado;
    }
    
    public void darBaja(Integer cod) throws Exception {
        strSQL = "update habitacion set vigenciaTipoHab=false where idhabitacion=" + cod;
        try {
            objConectar.ejecutarBD(strSQL);
        } catch (Exception e) {
            throw new Exception("Error al dar de baja la habitacion cls " + e.getMessage());
        }
    } */
}//FIN FIN
