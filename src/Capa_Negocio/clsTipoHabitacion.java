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
public class clsTipoHabitacion {

    clsJDBC objConectar = new clsJDBC();
    String strSQL;
    ResultSet rs = null;
    Connection con = null;
    Statement sent;

    public ResultSet listarTipoHabitacion() throws Exception {
        strSQL = "select * from tipo_habitacion";
        try {
            rs = objConectar.ConsultarBD(strSQL);
            return rs;
        } catch (Exception e) {
            throw new Exception("Error al consultar tipo de habitacion... " + e.getMessage() + "En la consulta... " + e);
        }
    }

    public Integer generarCodigoTipoHabitacion() throws Exception {
        strSQL = "Select COALESCE (Max (idtipohabitacion), 0) +1 as codigo from tipo_habitacion";
        try {
            rs = objConectar.ConsultarBD(strSQL);
            while (rs.next()) {
                return rs.getInt("codigo");
            }
        } catch (Exception e) {
            throw new Exception("Error al generar codigo de tipo de habitacion -- > " + e.getMessage());
        }
        return 0;
    }

    //INSERT
    public int registrarTipoHbitacion(int cod, String nom, String des, Double pre, boolean esta) throws Exception {
        strSQL = "insert into tipo_habitacion values (" + cod + ", '" + nom + "', '" + des + "', " + pre + " , " + esta + ")";
        try {
            int rp = objConectar.ejecutarBD(strSQL);
            return rp;
        } catch (Exception e) {
            throw new Exception("Error al registrar tipo habitacion " + e.getMessage());
        }
    }

    //BUSCAR
    public ResultSet buscarTipoHabitacion(Integer cod) throws Exception {
        strSQL = "select * from tipo_habitacion where idtipohabitacion =" + cod;
        try {
            rs = objConectar.ConsultarBD(strSQL);
            return rs;
        } catch (Exception e) {
            throw new Exception("Error al buscar tipo de habitacion " + e.getMessage());
        }
    }

    //ELIMINAR
//    public int eliminarTipoHabitacion(Integer cod) throws Exception {
//        strSQL = "delete from tipo_habitacion where idtipohabitacion =" + cod;
//        try {
//            int rp = objConectar.ejecutarBD(strSQL);
//            return rp;
//        } catch (Exception e) {
//            throw new Exception("Error al eliminar tipo de habitacion -->" + e.getMessage());
//        }
//    }
//    public void eliminarTipoHabitacion(int cod) throws Exception {
//        Integer cant = 0;
//        try {
//            strSQL = "select count(*) as total from habitacion where idTipoHabitacion=" + cod;
//            objConectar.conectar();
//            con = objConectar.getCon();
//            con.setAutoCommit(false);
//            sent = con.createStatement();
//            rs = sent.executeQuery(strSQL);
//            while (rs.next()) {
//                cant = rs.getInt("total");
//            }
//            if (cant > 0) {
//                strSQL = "update habitacion set vigencia=false where idTipoHabitacion=" + cod;
//                sent.executeUpdate(strSQL);
//                strSQL = "update tipo_Habitacion set vigencia=false where idTipoHabitacion=" + cod;
//                sent.executeUpdate(strSQL);
//            } else {
//                strSQL = "delete from tipo_Habitacion where idTipoHabitacion=" + cod;
//                sent.executeUpdate(strSQL);
//            }
//            con.commit();
//        } catch (Exception e) {
//            con.rollback();
//            throw new Exception("Error al eliminar tipo habitacion --> " + e.getMessage());
//        } finally {
//            objConectar.desconectar();
//        }
//    }
    public int eliminarTipoHabitacion(int cod) throws Exception {
        Integer cantHab = 0;
        try {
            rs = buscarTipoHabitacion(cod);
            if (!rs.next()) {
                return 0;
            }
            
            strSQL = "select count(*) as total from habitacion where idTipoHabitacion=" + cod;
            objConectar.conectar();
            con = objConectar.getCon();
            con.setAutoCommit(false);
            sent = con.createStatement();
            rs = sent.executeQuery(strSQL);
            if (rs.next()) {
                cantHab = rs.getInt("total");
            }
            if (cantHab > 0) {
                strSQL = "update habitacion set estadoHabitacion='M' where idTipoHabitacion=" + cod;
                sent.executeUpdate(strSQL);
                strSQL = "update tipo_Habitacion set vigencia=false where idTipoHabitacion=" + cod;
                sent.executeUpdate(strSQL);
            } else {
                strSQL = "delete from tipo_Habitacion where idTipoHabitacion=" + cod;
                sent.executeUpdate(strSQL);
            }
            con.commit();
            return 1;
        } catch (Exception e) {
            con.rollback();
            throw new Exception("Error al eliminar tipo habitación --> " + e.getMessage());
        } finally {
            objConectar.desconectar();
        }
    }

    //MODIFICAR
    public int modificarTipoHabitacion(int cod, String nom, String des, double pre, Boolean vig) throws Exception {
        strSQL = "update tipo_habitacion set nombreTipoHab='" + nom + "', descripcionTipoHab='" + des + "', precioTipoHab=" + pre
                + ", vigencia=" + vig + " where idTipoHabitacion=" + cod;
        try {
            int rp = objConectar.ejecutarBD(strSQL);
            return rp;
        } catch (Exception e) {
            throw new Exception("Error al modificar un tipo habitación --> " + e.getMessage());
        }
    }

    //DAR BAJA
//    public void darBajaTipoHab(int cod) throws Exception {
//        try {
//            objConectar.conectar();
//            con = objConectar.getCon();
//            con.setAutoCommit(false);
//            strSQL = "update tipo_habitacion set vigencia=false where idTipoHabitacion=" + cod;
//            objConectar.ejecutarBD(strSQL);
//            strSQL = "update habitacion set vigencia=false where idTipoHabitacion=" + cod;
//            objConectar.ejecutarBD(strSQL);
//            con.commit();
//        } catch (Exception e) {
//            con.rollback();
//            throw new Exception("Error al dar de baja tipo habitación --> " + e.getMessage());
//        } finally {
//            objConectar.desconectar();
//        }
//    }
//    public int darBajaTipoHabitacion(int cod) throws Exception {
//        Integer cant = 0;
//        try {
//            // Verificar si existe el tipo habitación
//            strSQL = "select count(*) as total from tipo_habitacion where idTipoHabitacion=" + cod;
//            objConectar.conectar();
//            con = objConectar.getCon();
//            con.setAutoCommit(false);
//            sent = con.createStatement();
//            rs = sent.executeQuery(strSQL);
//
//            if (rs.next()) {
//                cant = rs.getInt("total");
//            }
//
//            if (cant == 0) {
//                con.rollback();
//                return 0;
//            }
//
//            strSQL = "update tipo_habitacion set vigencia=false where idTipoHabitacion=" + cod;
//            objConectar.ejecutarBD(strSQL);
//            strSQL = "update habitacion set vigencia=false where idTipoHabitacion=" + cod;
//            objConectar.ejecutarBD(strSQL);
//
//            con.commit();
//            return 1;
//        } catch (Exception e) {
//            con.rollback();
//            throw new Exception("Error al dar de baja tipo habitación --> " + e.getMessage());
//        } finally {
//            objConectar.desconectar();
//        }
//    }
    public int darBajaTipoHabitacion(int cod) throws Exception {
        try {
            rs = buscarTipoHabitacion(cod);
            if (!rs.next()) {
                return 0; //No existe
            }

            boolean vigente = rs.getBoolean("vigencia");
            if (!vigente) {
                return 2; //Ya está dado de baja
            }

            objConectar.conectar();
            con = objConectar.getCon();
            con.setAutoCommit(false);
            strSQL = "update tipo_habitacion set vigencia=false where idTipoHabitacion=" + cod;
            objConectar.ejecutarBD(strSQL);
            strSQL = "update habitacion set estadoHabitacion='M' where idTipoHabitacion=" + cod;
            objConectar.ejecutarBD(strSQL);
            con.commit();
            return 1;
        } catch (Exception e) {
            con.rollback();
            throw new Exception("Error al dar de baja tipo habitación --> " + e.getMessage());
        } finally {
            objConectar.desconectar();
        }
    }

} //FINAL
