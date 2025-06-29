
package Capa_Negocio;

import Capa_Datos.clsJDBC;
import java.sql.ResultSet;

/**
 *
 * @author USUARIO
 */
public class clsCliente {

    clsJDBC objConectar = new clsJDBC();
    String strSQL;
    ResultSet rs = null;

    public ResultSet listarClientes() throws Exception {
        strSQL = "SELECT * FROM CLIENTE ORDER BY idCliente";
        try {
            rs = objConectar.ConsultarBD(strSQL);
            return rs;
        } catch (Exception e) {
            throw new Exception("Error al listar clientes --> " + e.getMessage());
        }
    }

    public ResultSet buscarCliente(Integer id) throws Exception {
        strSQL = "SELECT * FROM CLIENTE WHERE idCliente = " + id;
        try {
            rs = objConectar.ConsultarBD(strSQL);
            return rs;
        } catch (Exception e) {
            throw new Exception("Error al buscar cliente --> " + e.getMessage());
        }
    }

    public int darBajaCliente(Integer id) throws Exception {
        strSQL = "UPDATE CLIENTE SET vigencia = false WHERE idCliente = " + id;
        try {
            int rp = objConectar.ejecutarBD(strSQL);
            return rp;
        } catch (Exception e) {
            throw new Exception("Error al dar de baja al cliente --> " + e.getMessage());
        }
    }

    public void eliminarCliente(Integer id) throws Exception {
        strSQL = "DELETE FROM CLIENTE WHERE idCliente = " + id;
        try {
            objConectar.ejecutarBD(strSQL);
        } catch (Exception e) {
            throw new Exception("Error al eliminar cliente --> " + e.getMessage());
        }
    }

    public void modificarCliente(Integer id, String dni, String nombre, String apePat, String apeMat,
            String sexo, String telefono, String direccion, boolean vigencia) throws Exception {
        strSQL = "UPDATE CLIENTE SET dniCliente='" + dni + "', nombreCliente='" + nombre
                + "', apePaternoCliente='" + apePat + "', apeMaternoCliente='" + apeMat
                + "', sexoCliente='" + sexo + "', telefonoCliente='" + telefono
                + "', direccionCliente='" + direccion + "', vigencia=" + vigencia
                + " WHERE idCliente=" + id;
        try {
            objConectar.ejecutarBD(strSQL);
        } catch (Exception e) {
            throw new Exception("Error al modificar cliente --> " + e.getMessage());
        }

    }

    public Integer generarCodigoCliente() throws Exception {
        strSQL = "SELECT COALESCE(MAX(idCliente), 0) + 1 AS codigo FROM CLIENTE";
        try {
            rs = objConectar.ConsultarBD(strSQL);
            while (rs.next()) {
                return rs.getInt("codigo");
            }
        } catch (Exception e) {
            throw new Exception("Error al generar código de cliente --> " + e.getMessage());
        }
        return 0;
    }

    public void registrarCliente(String dni, String nombre, String apePat, String apeMat,
            String sexo, String telefono, String direccion, boolean vigencia) throws Exception {
        strSQL = "INSERT INTO CLIENTE (dniCliente, nombreCliente, apePaternoCliente, apeMaternoCliente, sexoCliente, telefonoCliente, direccionCliente, vigencia) "
                + "VALUES('" + dni + "','" + nombre + "','" + apePat + "','" + apeMat + "','" + sexo + "','" + telefono + "','" + direccion + "'," + vigencia + ")";
        try {
            objConectar.ejecutarBD(strSQL);
        } catch (Exception e) {
            throw new Exception("Error al registrar cliente --> " + e.getMessage());
        }
    }

    public ResultSet buscarClienteXDNI(String dnic) throws Exception {
        strSQL = "SELECT * FROM CLIENTE WHERE dni = " + dnic;
        try {
            rs = objConectar.ConsultarBD(strSQL);
            return rs;
        } catch (Exception e) {
            throw new Exception("Error al buscar cliente --> " + e.getMessage());
        }
    }
    
}
