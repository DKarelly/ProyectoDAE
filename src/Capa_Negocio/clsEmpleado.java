package Capa_Negocio;

import Capa_Datos.clsJDBC;
import java.sql.ResultSet;

/**
 *
 * @author Yaira / Chero
 */
public class clsEmpleado {

    clsJDBC objConectar = new clsJDBC();
    String strSQL;
    ResultSet rs = null;

    public String login(String usu, String con) throws Exception {

        strSQL = "select nombreempleado ||' '|| apepaternoempleado ||' '|| apematernoempleado as nombres "
                + " from empleado where nomUser = '"
                + usu + "' and contraseña = '" + con + "'";
        try {
            rs = objConectar.ConsultarBD(strSQL);
            while (rs.next()) {
                return rs.getString("nombres");
            }
        } catch (Exception e) {
            throw new Exception("Error al iniciar sesion --> " + e.getMessage());
        }
        return "";
    }

    public int obtenerCargo(String usu) throws Exception {
        strSQL = "select idtipoempleado from empleado where nomUser='" + usu + "'";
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

    public Boolean validarVigencia(String usu) throws Exception {
        strSQL = "select estadoempleado from empleado where nomUser='" + usu + "'";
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
        strSQL = "select count(*) as cantidad from empleado where nomUser = '" + usu + "'";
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
        strSQL = "select E.*, E.nombreempleado ||' '|| E.apePaternoEmpleado ||' ' ||E.apeMaternoEmpleado as nombreCompleto , "
                + " TP.nombreTipoEmp from empleado E inner join tipo_empleado TP on E.idTipoEmpleado=TP.idTipoEmpleado";

        try {
            rs = objConectar.ConsultarBD(strSQL);
            return rs;
        } catch (Exception e) {
            throw new Exception("Error al listar los empleados -->" + e.getMessage());
        }
    }

    public int registrarEmpleado(int idEmpleado, String dniEmpleado, int idTipoEmpleado, String nombreEmpleado, String apePaternoEmpleado,
            String apeMaternoEmpleado, boolean estadoEmpleado, String contrasena, char sexoEmpleado,
            String telefonoEmpleado, String fechaRegistroEmpleado, String fechaBajaEmpleado, String fechaNacimiento,
            String direccionEmpleado, String correo, String user) throws Exception {

        strSQL = "INSERT INTO EMPLEADO VALUES ("
                + idEmpleado + ", "
                + idTipoEmpleado + ", "
                + "'" + dniEmpleado + "', "
                + "'" + nombreEmpleado + "', "
                + "'" + apePaternoEmpleado + "', "
                + "'" + apeMaternoEmpleado + "', "
                + estadoEmpleado + ", "
                + "'" + contrasena + "', "
                + "'" + sexoEmpleado + "', "
                + "'" + telefonoEmpleado + "', "
                + "'" + fechaRegistroEmpleado + "', "
                + (fechaBajaEmpleado != null && !fechaBajaEmpleado.equals("") ? "'" + fechaBajaEmpleado + "'" : "NULL") + ", "
                + "'" + fechaNacimiento + "', "
                + "'" + direccionEmpleado + "', "
                + "'" + correo + "', "
                + "'" + user + "'"
                + ")";

        try {
            int resultado = objConectar.ejecutarBD(strSQL);
            return resultado;
        } catch (Exception e) {
            throw new Exception("Error al insertar el empleado --> " + e.getMessage());
        }
    }

    public ResultSet buscarEmpleado(int id) throws Exception {
        strSQL = "select E.* , TP.nombreTipoEmp from empleado E inner join tipo_empleado TP on E.idTipoEmpleado=TP.idTipoEmpleado where E.idEmpleado=" + id;

        try {
            rs = objConectar.ConsultarBD(strSQL);
            return rs;
        } catch (Exception e) {
            throw new Exception("Error al buscar el empleado --> " + e.getMessage());
        }

    }

    public int eliminarEmpleado(int id) throws Exception {
        strSQL = "delete from empleado where idEmpleado=" + id;
        try {
            int rp = objConectar.ejecutarBD(strSQL);
            return rp;
        } catch (Exception e) {
            throw new Exception("Error al eliminar el empleado -->" + e.getMessage());
        }
    }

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
            String telefonoEmpleado, String fechaRegistroEmpleado, String fechaBajaEmpleado, String fechaNacimiento,
            String direccionEmpleado, String correo, String user) throws Exception {

        strSQL = "UPDATE EMPLEADO SET "
                + "idTipoEmpleado = " + idTipoEmpleado + ", "
                + "dniEmpleado = '" + dniEmpleado + "', "
                + "nombreEmpleado = '" + nombreEmpleado + "', "
                + "apePaternoEmpleado = '" + apePaternoEmpleado + "', "
                + "apeMaternoEmpleado = '" + apeMaternoEmpleado + "', "
                + "estadoEmpleado = " + estadoEmpleado + ", "
                + "contraseña = '" + contrasena + "', "
                + "sexoEmpleado = '" + sexoEmpleado + "', "
                + "telefonoEmpleado = '" + telefonoEmpleado + "', "
                + "fechaRegistroEmpleado = '" + fechaRegistroEmpleado + "', "
                + "fechaBajaEmpleado = " + (fechaBajaEmpleado != null ? "'" + fechaBajaEmpleado + "'" : "NULL") + ", "
                + "fechaNacimiento = '" + fechaNacimiento + "', "
                + "direccionEmpleado = '" + direccionEmpleado + "', "
                + "correoEmpleado = '" + correo + "', "
                + "nomUser = '" + user + "' "
                + "WHERE idEmpleado = " + idEmpleado;

        try {
            int resultado = objConectar.ejecutarBD(strSQL);
            return resultado;
        } catch (Exception e) {
            throw new Exception("Error al modificar el empleado --> " + e.getMessage());
        }
    }

    public boolean dniExisteEnOtroEmpleado(String dni, int idEmpleadoActual) throws Exception {
        String sql = "select count(*) from empleado where dniEmpleado = '" + dni + "' and idEmpleado <> " + idEmpleadoActual;
        try {
            ResultSet rs = objConectar.ConsultarBD(sql);
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
            return false;
        } catch (Exception e) {
            throw new Exception("Error al verificar duplicidad de DNI --> " + e.getMessage());
        }
    }

    //-------------CAMBIO DE CONTRA-------------------
//    public boolean validarPreguntaRespuesta(String usuario, String respuesta) throws Exception {
//        strSQL = "SELECT respuesta FROM usuario WHERE nomusuario='" + usuario + "'";
//        try {
//            rs = objConectar.ConsultarBD(strSQL);
//            if (rs.next()) {
//                return rs.getString("respuesta").equalsIgnoreCase(respuesta);
//            }
//            return false;
//        } catch (Exception e) {
//            throw new Exception("Error al validar pregunta/respuesta");
//        }
//    }
//
//    public String obtenerPregunta(String usuario) throws Exception {
//        strSQL = "SELECT pregunta FROM usuario WHERE nomusuario='" + usuario + "'";
//        try {
//            rs = objConectar.ConsultarBD(strSQL);
//            if (rs.next()) {
//                return rs.getString("pregunta");
//            }
//            throw new Exception("Usuario no encontrado");
//        } catch (Exception e) {
//            throw new Exception("Error al obtener pregunta de seguridad");
//        }
//    }
//
//    public void cambiarClave(String usuario, String nuevaClave) throws Exception {
//        strSQL = "UPDATE usuario SET clave='" + nuevaClave + "' WHERE nomusuario='" + usuario + "'";
//        try {
//            objConectar.ejecutarBD(strSQL);
//        } catch (Exception e) {
//            throw new Exception("Error al cambiar contraseña");
//        }
//    }
}
