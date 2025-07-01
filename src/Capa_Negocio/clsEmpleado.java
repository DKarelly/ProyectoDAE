package Capa_Negocio;

import Capa_Datos.clsJDBC;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 *
 * @author Yaira / Chero
 */
public class clsEmpleado {

    clsJDBC objConectar = new clsJDBC();
    String strSQL;
    ResultSet rs = null;

    Connection micon = null;
    PreparedStatement ps;

    public static String nombreEmpleadoActivo;
    public static int idEmpleadoActivo;
    public static String usuarioEmpleadoActivo;
    public static String cargoEmpleadoActivo;

    public String obtenerNombreUsuario(String usu) throws Exception {
        strSQL = "SELECT nombreempleado || ' ' || apepaternoempleado || ' ' || apematernoempleado AS nombres FROM empleado WHERE usuarioEmpleado = '" + usu + "'";
        try {
            ResultSet rs = objConectar.ConsultarBD(strSQL);
            if (rs.next()) {
                return rs.getString("nombres");
            } else {
                throw new Exception("Usuario no encontrado.");
            }
        } catch (Exception e) {
            throw new Exception("Error al buscar cargo: " + e.getMessage());
        }
    }

    public int obtenerID(String usu) throws Exception {
        strSQL = "SELECT idempleado FROM empleado WHERE usuarioEmpleado = '" + usu + "'";
        try {
            ResultSet rs = objConectar.ConsultarBD(strSQL);
            if (rs.next()) {
                return rs.getInt("idempleado");
            } else {
                throw new Exception("Usuario no encontrado.");
            }
        } catch (Exception e) {
            throw new Exception("Error al buscar cargo: " + e.getMessage());
        }
    }

    public String login(String usu, String con) throws Exception {
        strSQL = "SELECT nombreempleado || ' ' || apepaternoempleado || ' ' || apematernoempleado AS nombres "
                + "FROM empleado "
                + "WHERE usuarioEmpleado = '" + usu + "' AND contraseña = '" + con + "'";

        try {
            rs = objConectar.ConsultarBD(strSQL);
            if (rs.next()) {
                return rs.getString("nombres");
            }
        } catch (Exception e) {
            throw new Exception("Error al iniciar sesión --> " + e.getMessage());
        }
        return "";
    }

    public int obtenerCargo(String usu) throws Exception {
        strSQL = "SELECT idtipoempleado FROM empleado WHERE usuarioEmpleado = '" + usu + "'";
        try {
            ResultSet rs = objConectar.ConsultarBD(strSQL);
            if (rs.next()) {
                return rs.getInt("idtipoempleado");
            } else {
                throw new Exception("Usuario no encontrado.");
            }
        } catch (Exception e) {
            throw new Exception("Error al buscar cargo: " + e.getMessage());
        }
    }

    public ResultSet listarRol(int idEmpleado) throws Exception {
        strSQL = "SELECT TE.rol "
                + "FROM empleado E "
                + "INNER JOIN tipo_empleado TE ON E.idtipoempleado = TE.idtipoempleado "
                + "WHERE E.idempleado = ?";

        try {
            // Usando PreparedStatement para evitar SQL injection
            objConectar.conectar();
            micon = objConectar.getCon();
            ps = micon.prepareStatement(strSQL);
            ps.setInt(1, idEmpleado);

            return ps.executeQuery();
        } catch (Exception e) {
            throw new Exception("Error al obtener el rol del empleado: " + e.getMessage());
        }
        // Nota: La conexión se debe cerrar en el método que consume el ResultSet
    }

    public Boolean validarVigencia(String usu) throws Exception {
        strSQL = "select estadoempleado from empleado where usuarioEmpleado='" + usu + "'";
        try {
            rs = objConectar.ConsultarBD(strSQL);
            while (rs.next()) {
                return rs.getBoolean("estadoempleado");
            }
        } catch (Exception e) {
            throw new Exception("Error al validar usuario ... " + e.getMessage());
        }
        return false;
    }

    public Boolean existeUser(String usu) throws Exception {
        strSQL = "SELECT COUNT(*) AS cantidad FROM empleado WHERE usuarioEmpleado = '" + usu + "'";
        try {
            rs = objConectar.ConsultarBD(strSQL);
            if (rs.next()) {
                return rs.getInt("cantidad") > 0;
            }
        } catch (Exception e) {
            throw new Exception("Error al verificar existencia del usuario: " + e.getMessage());
        }
        return false;
    }

    public Integer generarCodigoEmpleado() throws Exception {
        strSQL = "select coalesce(Max(idEmpleado),0)+1 as codigo from empleado";

        try {
            rs = objConectar.ConsultarBD(strSQL);

            while (rs.next()) {
                return rs.getInt("codigo");
            }
        } catch (Exception e) {
            throw new Exception("Error al generar código de empleado -->" + e.getMessage());
        }
        return 0;
    }

    public ResultSet listarEmpleados() throws Exception {
        strSQL = "SELECT E.*, "
                + "E.nombreEmpleado || ' ' || E.apePaternoEmpleado || ' ' || E.apeMaternoEmpleado AS nombreCompleto, "
                + "TP.rol AS tipoEmpleado "
                + "FROM empleado E "
                + "INNER JOIN tipo_empleado TP ON E.idTipoEmpleado = TP.idTipoEmpleado";

        try {
            rs = objConectar.ConsultarBD(strSQL);
            return rs;
        } catch (Exception e) {
            throw new Exception("Error al listar los empleados --> " + e.getMessage());
        }
    }

    public int registrarEmpleado(int idEmpleado, int idTipoEmpleado, String nombreEmpleado, String apePaternoEmpleado,
            String apeMaternoEmpleado, String dniEmpleado, String usuarioEmpleado, String contrasena,
            boolean estadoEmpleado, char sexoEmpleado, String telefono, String direccion,
            String correo, String fechaRegistroEmpleado, String fechaBajaEmpleado) throws Exception {

        strSQL = "INSERT INTO EMPLEADO (idEmpleado, idTipoEmpleado, nombreEmpleado, apePaternoEmpleado, apeMaternoEmpleado, "
                + "dniEmpleado, usuarioEmpleado, contraseña, estadoEmpleado, sexoEmpleado, telefono, direccion, "
                + "correo, fechaRegistroEmpleado, fechaBajaEmpleado) VALUES ("
                + idEmpleado + ", "
                + idTipoEmpleado + ", "
                + "'" + nombreEmpleado + "', "
                + "'" + apePaternoEmpleado + "', "
                + "'" + apeMaternoEmpleado + "', "
                + "'" + dniEmpleado + "', "
                + "'" + usuarioEmpleado + "', "
                + "'" + contrasena + "', "
                + estadoEmpleado + ", "
                + "'" + sexoEmpleado + "', "
                + "'" + telefono + "', "
                + "'" + direccion + "', "
                + "'" + correo + "', "
                + "'" + fechaRegistroEmpleado + "', "
                + (fechaBajaEmpleado != null && !fechaBajaEmpleado.isEmpty() ? "'" + fechaBajaEmpleado + "'" : "NULL")
                + ")";

        try {
            return objConectar.ejecutarBD(strSQL);
        } catch (Exception e) {
            throw new Exception("Error al insertar el empleado --> " + e.getMessage());
        }
    }

    public ResultSet buscarEmpleado(int id) throws Exception {
        strSQL = "SELECT E.*, TP.rol AS nombreTipoEmp "
                + "FROM empleado E "
                + "INNER JOIN tipo_empleado TP ON E.idTipoEmpleado = TP.idTipoEmpleado "
                + "WHERE E.idEmpleado = " + id;

        try {
            rs = objConectar.ConsultarBD(strSQL);
            return rs;
        } catch (Exception e) {
            throw new Exception("Error al buscar el empleado --> " + e.getMessage());
        }
    }

//    public int eliminarEmpleado(int id) throws Exception {
//        strSQL = "delete from empleado where idEmpleado=" + id;
//        try {
//            int rp = objConectar.ejecutarBD(strSQL);
//            return rp;
//        } catch (Exception e) {
//            throw new Exception("Error al eliminar el empleado -->" + e.getMessage());
//        }
//    }
    public int darBaja(int id) throws Exception {
        strSQL = "update empleado set estadoEmpleado = false, fechaBajaEmpleado = current_date where idEmpleado = " + id;
        try {
            int rp = objConectar.ejecutarBD(strSQL);
            return rp;
        } catch (Exception e) {
            throw new Exception("Error al dar de baja al empleado " + e.getMessage());
        }
    }

    public int modificarEmpleado(int idEmpleado, String dniEmpleado, int idTipoEmpleado, String nombreEmpleado, String apePaternoEmpleado,
            String apeMaternoEmpleado, boolean estadoEmpleado, String contrasena, char sexoEmpleado,
            String telefono, String fechaRegistroEmpleado, String fechaBajaEmpleado,
            String direccion, String correo, String user) throws Exception {

        strSQL = "UPDATE EMPLEADO SET "
                + "idTipoEmpleado = " + idTipoEmpleado + ", "
                + "dniEmpleado = '" + dniEmpleado + "', "
                + "nombreEmpleado = '" + nombreEmpleado + "', "
                + "apePaternoEmpleado = '" + apePaternoEmpleado + "', "
                + "apeMaternoEmpleado = '" + apeMaternoEmpleado + "', "
                + "estadoEmpleado = " + estadoEmpleado + ", "
                + "contraseña = '" + contrasena + "', "
                + "sexoEmpleado = '" + sexoEmpleado + "', "
                + "telefono = '" + telefono + "', "
                + "fechaRegistroEmpleado = '" + fechaRegistroEmpleado + "', "
                + "fechaBajaEmpleado = " + (fechaBajaEmpleado != null && !fechaBajaEmpleado.isEmpty() ? "'" + fechaBajaEmpleado + "'" : "NULL") + ", "
                + "direccion = '" + direccion + "', "
                + "correo = '" + correo + "', "
                + "usuarioEmpleado = '" + user + "' "
                + "WHERE idEmpleado = " + idEmpleado;

        try {
            return objConectar.ejecutarBD(strSQL);
        } catch (Exception e) {
            throw new Exception("Error al modificar el empleado --> " + e.getMessage());
        }
    }

    public boolean dniExisteEnOtroEmpleado(String dni, int idEmpleadoActual) throws Exception {
        String sql = "SELECT COUNT(*) AS cantidad FROM empleado WHERE dniEmpleado = '" + dni + "' AND idEmpleado <> " + idEmpleadoActual;
        try {
            ResultSet rs = objConectar.ConsultarBD(sql);
            if (rs.next()) {
                return rs.getInt("cantidad") > 0;
            }
            return false;
        } catch (Exception e) {
            throw new Exception("Error al verificar duplicidad de DNI --> " + e.getMessage());
        }
    }

    //-------------CAMBIO DE CONTRA-------------------
    public void cambiarClave(String usuario, String nuevaClave) throws Exception {
        strSQL = "UPDATE empleado SET contraseña='" + nuevaClave + "' WHERE usuarioEmpleado='" + usuario + "'";
        try {
            objConectar.ejecutarBD(strSQL);
        } catch (Exception e) {
            throw new Exception("Error al cambiar contraseña");
        }
    }

    public ResultSet buscarEmpleadoReserva(int id) throws Exception {
        strSQL = "SELECT E.nombreEmpleado || ' ' || E.apePaternoEmpleado || ' ' || E.apeMaternoEmpleado as nombreCompleto, TP.rol AS rol "
                + "FROM empleado E "
                + "INNER JOIN tipo_empleado TP ON E.idTipoEmpleado = TP.idTipoEmpleado "
                + "WHERE E.idEmpleado = " + id;

        try {
            rs = objConectar.ConsultarBD(strSQL);
            return rs;
        } catch (Exception e) {
            throw new Exception("Error al buscar el empleado --> " + e.getMessage());
        }
    }

}
