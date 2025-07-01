//
package Capa_Negocio;

import Capa_Datos.clsJDBC;
import java.sql.ResultSet;

/**
 *
 * @author Mauricio
 */
public class clsServicio {

    clsJDBC objConectar = new clsJDBC();
    String strSQL; //Cadena que almacena la instruccion de la consulta
    ResultSet rs = null; //RESULTADO de la consulta

    public ResultSet listarServicio() throws Exception {
        strSQL = "select * from servicio";
        try {
            rs = objConectar.ConsultarBD(strSQL); //Aplicar el objeto con consultar BD
            //Envia la cadena de la consulta 
            return rs;
        } catch (Exception e) {
            throw new Exception("Error al consultar servicio: " + e.getMessage() + "En la consulta: " + e);
        }
    }

    //Va a generar el codigo de la marca que corresponde
    public Integer generarCodigoServicio() throws Exception {
        strSQL = "Select COALESCE (Max (idservicio), 0) +1 as codigo from servicio";
        /* COALESCE: evalua entre el MAX o si devuelve el valor 0
        +1 suma al nuevo registro*/

        try {
            rs = objConectar.ConsultarBD(strSQL);

            while (rs.next()) {

                //esta consulta SOLO RETORNA UN REGISTRO
                return rs.getInt("codigo");
            }
        } catch (Exception e) {
            throw new Exception("Error al generar codigo de servicio -- > " + e.getMessage());
        }
        return 0;
    }

    // insertar un servicio
    public void registrarServicio(int cod, String nom, boolean est, String des, double precio) throws Exception {
        // Armamos el SQL incluyendo todos los campos obligatorios
        strSQL = "INSERT INTO servicio VALUES (" + cod + ", '" + nom + "', " + est + ", '" + des + "', " + precio + ")";

        try {
            objConectar.ejecutarBD(strSQL);
        } catch (Exception e) {
            throw new Exception("Error al registrar el servicio --> " + e.getMessage());
        }
    }

    //PARA BUSCAR
    public ResultSet buscarServicio(Integer cod) throws Exception {
        strSQL = "select * from servicio where idservicio=" + cod;
        try {
            rs = objConectar.ConsultarBD(strSQL);
            return rs;
        } catch (Exception e) {
            throw new Exception("Error al buscar servicio " + e);
        }

    }

//    public void eliminarServicio(Integer cod) throws Exception {
//        strSQL = "delete from servicio where idservicio=" + cod;
//        try {
//            objConectar.ejecutarBD(strSQL);
//        } catch (Exception e) {
//            throw new Exception("Error al eliminar servicio");
//        }
//    }
    public void darBajaServicio(Integer cod) throws Exception {
        strSQL = "update servicio set estado=false where idservicio=" + cod;
        try {
            objConectar.ejecutarBD(strSQL);
        } catch (Exception e) {
            throw new Exception("Error al dar de baja el servicio");
        }
    }

    public void modificarServicio(int cod, String nom, boolean est, String des, double precio) throws Exception {
        strSQL = "UPDATE servicio SET "
                + "nombreservicio = '" + nom + "', "
                + "estado = " + est + ", "
                + "descripción = '" + des + "', "
                + "precioPorServicio = " + precio + " "
                + "WHERE idservicio = " + cod;

        try {
            objConectar.ejecutarBD(strSQL);
        } catch (Exception e) {
            throw new Exception("Error al modificar el servicio --> " + e.getMessage());
        }
    }

    public Integer obtenerCodigoServicio(String nom) throws Exception {
        strSQL = "select idservicio from servicio where nombreservicio='" + nom + "'";
        try {
            rs = objConectar.ConsultarBD(strSQL);
            if (rs.next()) {
                return rs.getInt("idservicio");
            }
        } catch (Exception e) {
            throw new Exception("Error al buscar servicio" + e.getMessage());
        }
        return 0;
    }
    
    public ResultSet filtrarServicios(String nombre) throws Exception {
        strSQL = "SELECT "
                + "idServicio, "
                + "nombreServicio, "
                + "descripción, "
                + "precioPorServicio, "
                + "estado "
                + "FROM SERVICIO "
                + "WHERE nombreServicio ILIKE '%" + nombre + "%' "
                + "ORDER BY nombreServicio ASC";

        try {
            rs = objConectar.ConsultarBD(strSQL);
            return rs;
        } catch (Exception e) {
            throw new Exception("Error al filtrar servicios --> " + e.getMessage());
        }
    }
}
