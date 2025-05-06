//
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Capa_Negocio;

import Capa_Datos.clsJDBC;
import java.sql.ResultSet;

/**
 *
 * @author User
 */
public class clsHabitacion {

    clsJDBC objConectar = new clsJDBC();
    String strSQL;
    ResultSet rs = null;

    public ResultSet listarHabitacion() throws Exception {
        strSQL = "SELECT HA.idhabitacion, TH.nombretipohab, HA.estadohabitacion,HA.descripcionhabitacion "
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

    public int registrar(Integer idHab, Integer idTip, String est, String nom) throws Exception {
        strSQL = "INSERT INTO habitacion VALUES (" + idHab + ", " + idTip + ", '" + est + "', '" + nom + "');";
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
            if (rs.next()) return rs.getInt("idtipohabitacion");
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

    public int modificar(Integer idHat, Integer idTipHab, String est, String desc) throws Exception {
        strSQL = "UPDATE habitacion SET "
                + "idtipohabitacion= " + idTipHab + ", "
                + "estadohabitacion = '" + est + "', "
                + "descripcionhabitacion = '" + desc + "' "
                + "WHERE idhabitacion = " + idHat;
        try {
            int rp = objConectar.ejecutarBD(strSQL);
            return rp;
        } catch (Exception e) {
            throw new Exception("Error al modificar habitacion cls " + e.getMessage());
        }
    }

    public int eliminarEmpleado(Integer id) throws Exception {
        strSQL = "delete from habitacion where idhabitacion='" + id + "'";
        try {
            int rp = objConectar.ejecutarBD(strSQL);
            return rp;
        } catch (Exception e) {
            throw new Exception("Error al eliminar habitacion cls --> " + e.getMessage());
        }
    }

}//FIN FIN
