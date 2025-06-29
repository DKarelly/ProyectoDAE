/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Capa_Negocio;

import Capa_Datos.clsJDBC;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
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
    
    public Integer generarCodigoReserva() throws Exception {
        strSQL = "SELECT COALESCE (max (idreserva) , 0) +1 AS codigo FROM reserva;";
        try {
            rs = objConectar.ConsultarBD(strSQL);
            while (rs.next()) {
                return rs.getInt("codigo");
            }
        } catch (Exception e) {

            throw new Exception("Error al generar codigo de reserva CLS -> " + e.getMessage());
        }
        return 0;
    }
    
    public ResultSet buscarReserva(Integer reser) throws Exception {
        strSQL = "SELECT RE.*, CLI.dni, CLI.nombrecliente, CLI.apepaterno, CLI.apematerno, EMP.nombreempleado "
               + "FROM RESERVA RE "
               + "INNER JOIN CLIENTE CLI ON CLI.idcliente = RE.idcliente "
               + "INNER JOIN EMPLEADO EMP ON EMP.idempleado = RE.idempleado "
               + "WHERE idreserva = " + reser;
        try {
            rs = objConectar.ConsultarBD(strSQL);
            return rs;
        } catch (Exception e) {
            throw new Exception("Error al buscar reserva cls -> " + e.getMessage());
        }
    }
    
    public ResultSet listarReserva() throws Exception {
        strSQL = "SELECT RE.*, CLI.dni, CLI.nombrecliente, CLI.apepaterno, CLI.apematerno, EMP.nombreempleado "
               + "FROM RESERVA RE "
               + "INNER JOIN CLIENTE CLI ON CLI.idcliente = RE.idcliente "
               + "INNER JOIN EMPLEADO EMP ON EMP.idempleado = RE.idempleado ";
        try {
            rs = objConectar.ConsultarBD(strSQL);
            return rs;
        } catch (Exception e) {
            throw new Exception("Error al listar reservas cls -> " + e.getMessage());
        }
    }
/* INSERT INTO public.reserva(
	idreserva, idcliente, idempleado, estado, fecharegistro, horaregistro, medioreserva)
	VALUES (?, ?, ?, ?, ?, ?, ?);     */
    public void registrar(int cod, int idcli, int idem, boolean est, String fec, String med) throws Exception {

        try {
            objConectar.conectar();
            con = objConectar.getCon();
            con.setAutoCommit(false); //BEGIN -> Inicio de la transaccion
            sent = con.createStatement();
            //QUE GUARDE EL USUARIO QUE SE ESTA CONECTANDO
            //REGISTRAR UNA VENTA
            strSQL = "INSERT INTO reserva VALUES (" + cod + ", " + idcli + ", " + idem + ", " 
                    + est + ", '" + fec + "', CURRENT_TIME, '" + med + "' ) ; ";
            sent.executeUpdate(strSQL);

            con.commit(); //COMIT -> si la transaccion es correcta
        } catch (Exception e) {
            con.rollback();; //Para los errores en alguna de las instrucciones
            throw new Exception("Error al registrar una venta cls -> " + e.getMessage());
        } finally {

        }
    }
    
    
}
