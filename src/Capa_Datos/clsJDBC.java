/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Capa_Datos;

import java.sql.Connection;
import java.sql.Statement;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.ResultSet;


/**
 *
 * @author User
 */
public class clsJDBC {
    private String driver;
    private String url;
    private String user;
    private String password;
    private Connection con;
    private Statement sent;

    public clsJDBC() {
        this.driver = "org.postgresql.Driver";
        this.url = "jdbc:postgresql://localhost:5432/PROYECTO_DAE_G1";
        this.user = "postgres";
        this.password = "1";
        this.con = null;
        this.sent = null;
    }
    
    //Operador conectar
    public void conectar() throws Exception{
        try {
            Class.forName(driver);
            con = DriverManager.getConnection(url, user, password);
        } catch (ClassNotFoundException | SQLException ex) {
            throw new Exception("Error al conectar a la BD");
        } 
    }
    
    //Operador desconectar
    public void desconectar() throws Exception{
        try {
            con.close();
        } catch (SQLException ex) {
            throw new Exception("Error al desconectar la BD");
        }
    }
    
    public ResultSet ConsultarBD(String strSQL) throws Exception{
        ResultSet rs=null;
        try {
            conectar();
            sent=con.createStatement();
            rs = sent.executeQuery(strSQL);
            return rs;

        } catch (Exception e) {
            throw new Exception("Error al ejecutar consulta: "+ e.getMessage());
            
        } finally {
            if (con != null) {
                desconectar();
            }
            
        }
    }
    
    
    
    //CODIGO ADICIONAL
    // insert, update, delete
    public int ejecutarBD (String strSQL) throws Exception {
        try {
            conectar();
            sent = con. createStatement() ;
            int rp = sent.executeUpdate(strSQL);
            return rp;
        } catch (Exception e) {
            throw new Exception ("Error al ejecutar Update -- > " + e.getMessage());
            
        } finally {
            if (con != null) {
                desconectar();
            }
        }
    }

    public Connection getCon() {
        return con;
    }
    

    
}
