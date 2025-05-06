//
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Capa_Negocio;

import Capa_Datos.clsJDBC;
import java.sql.*;

/**
 *
 * @author jasso
 */
public class clsEmpresa {

    clsJDBC objConectar = new clsJDBC();
    String strSQL;
    ResultSet rs = null;

    // Listar todas las empresas
    public ResultSet listarEmpresa() throws Exception {
        strSQL = "SELECT * FROM empresa";
        try {
            rs = objConectar.ConsultarBD(strSQL);
            return rs;
        } catch (Exception e) {
            throw new Exception("Error al listar empresas: " + e.getMessage());
        }
    }

// Generar nuevo código para empresa
    public Integer generarCodigoEmpresa() throws Exception {
        strSQL = "SELECT COALESCE(MAX(idempresa), 0) + 1 AS codigo FROM empresa";
        try {
            rs = objConectar.ConsultarBD(strSQL);
            if (rs.next()) {
                return rs.getInt("codigo");
            }
        } catch (Exception e) {
            throw new Exception("Error al generar código de empresa: " + e.getMessage());
        }
        return 0;
    }

// Registrar nueva empresa
    public void registrarEmpresa(int cod, String ruc, String nombre, String razon, String telefono, String direccion) throws Exception {
        strSQL = "INSERT INTO empresa(idempresa, rucempresa, nombreempresa, razonempresa, telefonoempresa, direccionempresa) "
                + "VALUES (" + cod + ", '" + ruc + "', '" + nombre + "', '" + razon + "', '" + telefono + "', '" + direccion + "')";
        try {
            objConectar.ejecutarBD(strSQL);
        } catch (Exception e) {
            throw new Exception("Error al registrar empresa: " + e.getMessage());
        }
    }

// Buscar empresa por ID
    public ResultSet buscarEmpresa(Integer cod) throws Exception {
        strSQL = "SELECT * FROM empresa WHERE idempresa = " + cod;
        try {
            rs = objConectar.ConsultarBD(strSQL);
            return rs;
        } catch (Exception e) {
            throw new Exception("Error al buscar empresa: " + e.getMessage());
        }
    }

// Eliminar empresa
    public void eliminarEmpresa(Integer cod) throws Exception {
        strSQL = "DELETE FROM empresa WHERE idempresa = " + cod;
        try {
            objConectar.ejecutarBD(strSQL);
        } catch (Exception e) {
            throw new Exception("Error al eliminar empresa: " + e.getMessage());
        }
    }

// Modificar empresa
    public void modificarEmpresa(int cod, String ruc, String nombre, String razon, String telefono, String direccion) throws Exception {
        strSQL = "UPDATE empresa SET "
                + "rucempresa = '" + ruc + "', "
                + "nombreempresa = '" + nombre + "', "
                + "razonempresa = '" + razon + "', "
                + "telefonoempresa = '" + telefono + "', "
                + "direccionempresa = '" + direccion + "' "
                + "WHERE idempresa = " + cod;
        try {
            objConectar.ejecutarBD(strSQL);
        } catch (Exception e) {
            throw new Exception("Error al modificar empresa: " + e.getMessage());
        }
    }

// Obtener ID de empresa por nombre
    public Integer obtenerCodigoEmpresa(String nombre) throws Exception {
        strSQL = "SELECT idempresa FROM empresa WHERE nombreempresa = '" + nombre + "'";
        try {
            rs = objConectar.ConsultarBD(strSQL);
            if (rs.next()) {
                return rs.getInt("idempresa");
            }
        } catch (Exception e) {
            throw new Exception("Error al obtener código de empresa: " + e.getMessage());
        }
        return 0;
    }

}
