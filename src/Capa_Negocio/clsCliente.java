package Capa_Negocio;

import Capa_Datos.clsJDBC;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

/**
 *
 * @author USUARIO
 */
public class clsCliente {

    clsJDBC objConectar = new clsJDBC();
    String strSQL;
    ResultSet rs = null;
    Connection con = null;
    Statement sent;

    public ResultSet listarClientes() throws Exception {
        // Consulta SQL ajustada para obtener los nombres del país y tipo de documento
        strSQL = "SELECT "
                + "c.idCliente, "
                + "c.dni, "
                + "c.nombreCliente, "
                + "c.apePaterno, "
                + "c.apeMaterno, "
                + "c.sexo, "
                + "c.fechaNacimiento, "
                + "c.ruc, "
                + "c.nombreEmpresa, "
                + "c.razonSocial, "
                + "c.telefono, "
                + "c.direccion, "
                + "c.correo, "
                + "p.nombrePais AS pais, "
                + "t.nombreTipoDoc AS tipoDocumento, "
                + "c.vigencia "
                + "FROM CLIENTE c "
                + "JOIN PAIS p ON c.idPais = p.idPais "
                + "JOIN TIPO_DOC t ON c.idTipoDocumento = t.idTipoDocumento "
                + "ORDER BY c.idCliente";

        try {
            rs = objConectar.ConsultarBD(strSQL); // Ejecuta la consulta y devuelve el ResultSet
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

    public ResultSet buscarClienteXDNI(String dnic) throws Exception {
        strSQL = "SELECT * FROM CLIENTE WHERE dni = " + dnic;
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
            String sexo, String fechaNacimiento, String rucEmpresa, String nombreEmpresa, String razonEmpresa,
            String telefono, String direccion, String correo, int idPais, int idTipoDocumento, boolean vigencia) throws Exception {

        strSQL = "UPDATE CLIENTE SET "
                + "dni = '" + dni + "', "
                + "nombreCliente = '" + nombre + "', "
                + "apePaterno = '" + apePat + "', "
                + "apeMaterno = '" + apeMat + "', "
                + "sexo = '" + sexo + "', "
                + "fechaNacimiento = '" + fechaNacimiento + "', "
                + "ruc = '" + rucEmpresa + "', "
                + "nombreEmpresa = '" + nombreEmpresa + "', "
                + "razonSocial = '" + razonEmpresa + "', "
                + "telefono = '" + telefono + "', "
                + "direccion = '" + direccion + "', "
                + "correo = '" + correo + "', "
                + "idPais = " + idPais + ", "
                + "idTipoDocumento = " + idTipoDocumento + ", "
                + "vigencia = " + vigencia + " "
                + "WHERE idCliente = " + id;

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

    public ResultSet listarPais() throws Exception {
        strSQL = "select * from pais";
        try {
            rs = objConectar.ConsultarBD(strSQL);
            return rs;
        } catch (Exception e) {
            throw new Exception("Error al consultar pais " + e.getMessage() + "En la consulta... " + e);
        }
    }

    public ResultSet listarTipoDocumento() throws Exception {
        strSQL = "select * from TIPO_DOC";
        try {
            rs = objConectar.ConsultarBD(strSQL);
            return rs;
        } catch (Exception e) {
            throw new Exception("Error al consultar tipo de documento " + e.getMessage() + "En la consulta... " + e);
        }
    }

    public String obtenerNombrePais(int idPais) throws Exception {
        String nombrePais = "";
        String strSQL = "SELECT nombrePais FROM PAIS WHERE idPais = " + idPais;

        try {
            ResultSet rs = objConectar.ConsultarBD(strSQL);
            if (rs.next()) {
                nombrePais = rs.getString("nombrePais");
            }
            rs.close();
        } catch (Exception e) {
            throw new Exception("Error al obtener nombre del país --> " + e.getMessage());
        }

        return nombrePais;
    }

    public String obtenerNombreTipoDocumento(int idTipoDoc) throws Exception {
        String nombreTipoDoc = "";
        String strSQL = "SELECT nombreTipoDoc FROM TIPO_DOC WHERE idTipoDocumento = " + idTipoDoc;

        try {
            ResultSet rs = objConectar.ConsultarBD(strSQL);
            if (rs.next()) {
                nombreTipoDoc = rs.getString("nombreTipoDoc");
            }
            rs.close();
        } catch (Exception e) {
            throw new Exception("Error al obtener tipo de documento --> " + e.getMessage());
        }

        return nombreTipoDoc;
    }

    // Método para obtener el ID de un tipo de documento
    public int obtenerIdTipoDocumento(String nombreTipoDoc) throws Exception {
        String sql = "SELECT idTipoDocumento FROM TIPO_DOC WHERE nombreTipoDoc = '" + nombreTipoDoc + "'";
        rs = objConectar.ConsultarBD(sql); // Usamos ConsultarBD para obtener el ResultSet
        if (rs.next()) {
            return rs.getInt("idTipoDocumento");
        }
        return 0; // Si no se encuentra el tipo de documento, retornamos -1
    }

    public int obtenerIdPais(String nombrePais) throws Exception {
        String sql = "SELECT idPais FROM pais WHERE nombrePais = '" + nombrePais + "'";
        rs = objConectar.ConsultarBD(sql); // Usamos ConsultarBD para obtener el ResultSet
        if (rs.next()) {
            return rs.getInt("idPais");
        }
        return 0; // Si no se encuentra el tipo de documento, retornamos -1
    }

    public void registrarCliente(String dni, String nombre, String apePat, String apeMat,
            String sexo, String fechaNacimiento, // <-- Nuevo parámetro
            String rucEmpresa, String nombreEmpresa,
            String razonEmpresa, String telefono, String direccion,
            String correo, int idPais, int idTipoDocumento, boolean vigencia) throws Exception {

        // SQL actualizado con la columna fechaNacimiento
        strSQL = "INSERT INTO CLIENTE (dni, nombreCliente, apePaterno, apeMaterno, "
                + "sexo, fechaNacimiento, ruc, nombreEmpresa, razonSocial, telefono, direccion, correo, "
                + "idPais, idTipoDocumento, vigencia) "
                + "VALUES('" + dni + "', '" + nombre + "', '" + apePat + "', '" + apeMat + "', '" + sexo + "', '"
                + fechaNacimiento + "', '" + rucEmpresa + "', '" + nombreEmpresa + "', '" + razonEmpresa + "', '"
                + telefono + "', '" + direccion + "', '" + correo + "', " + idPais + ", "
                + idTipoDocumento + ", " + vigencia + ")";

        try {
            objConectar.ejecutarBD(strSQL);
        } catch (Exception e) {
            throw new Exception("Error al registrar cliente --> " + e.getMessage());
        }
    }

    public ResultSet filtrarClientes(String filtroNombre, String filtroNroDoc, boolean esNatural) throws Exception {
        String sql;

        if (esNatural) {
            sql = "SELECT c.idCliente, c.dni, c.nombreCliente, c.apePaterno, c.apeMaterno, "
                    + "c.telefono, c.correo, td.nombreTipoDoc AS tipoDocumento "
                    + "FROM CLIENTE c "
                    + "JOIN TIPO_DOC td ON c.idTipoDocumento = td.idTipoDocumento "
                    + "WHERE c.dni IS NOT NULL "
                    + "AND (c.nombreCliente ILIKE '%" + filtroNombre + "%' OR '" + filtroNombre + "' = '') "
                    + "AND (c.dni ILIKE '%" + filtroNroDoc + "%' OR '" + filtroNroDoc + "' = '') "
                    + "ORDER BY c.idCliente";
        } else {
            sql = "SELECT c.idCliente, c.ruc, c.razonSocial, "
                    + "c.telefono, c.correo, td.nombreTipoDoc AS tipoDocumento "
                    + "FROM CLIENTE c "
                    + "JOIN TIPO_DOC td ON c.idTipoDocumento = td.idTipoDocumento "
                    + "WHERE c.ruc IS NOT NULL "
                    + "AND (c.razonSocial ILIKE '%" + filtroNombre + "%' OR '" + filtroNombre + "' = '') "
                    + "AND (c.ruc ILIKE '%" + filtroNroDoc + "%' OR '" + filtroNroDoc + "' = '') "
                    + "ORDER BY c.idCliente";
        }

        try {
            return objConectar.ConsultarBD(sql);
        } catch (Exception e) {
            throw new Exception("Error al filtrar clientes: " + e.getMessage());
        }
    }

    public ResultSet filtrarClientes2(String filtroNombre, String filtroNroDoc, boolean esNatural) throws Exception {
        String sql;

        if (esNatural) {
            sql = "SELECT DISTINCT c.idCliente, c.dni, c.nombreCliente, c.apePaterno, c.apeMaterno, "
                    + "c.telefono, c.correo, td.nombreTipoDoc AS tipoDocumento "
                    + "FROM CLIENTE c "
                    + "JOIN TIPO_DOC td ON c.idTipoDocumento = td.idTipoDocumento "
                    + "JOIN RESERVA r ON c.idCliente = r.idCliente "
                    + "WHERE c.dni IS NOT NULL "
                    + "AND (c.nombreCliente ILIKE '%" + filtroNombre + "%' OR '" + filtroNombre + "' = '') "
                    + "AND (c.dni ILIKE '%" + filtroNroDoc + "%' OR '" + filtroNroDoc + "' = '') "
                    + "ORDER BY c.idCliente";
        } else {
            sql = "SELECT DISTINCT c.idCliente, c.ruc, c.razonSocial, "
                    + "c.telefono, c.correo, td.nombreTipoDoc AS tipoDocumento "
                    + "FROM CLIENTE c "
                    + "JOIN TIPO_DOC td ON c.idTipoDocumento = td.idTipoDocumento "
                    + "JOIN RESERVA r ON c.idCliente = r.idCliente "
                    + "WHERE c.ruc IS NOT NULL "
                    + "AND (c.razonSocial ILIKE '%" + filtroNombre + "%' OR '" + filtroNombre + "' = '') "
                    + "AND (c.ruc ILIKE '%" + filtroNroDoc + "%' OR '" + filtroNroDoc + "' = '') "
                    + "ORDER BY c.idCliente";
        }

        try {
            return objConectar.ConsultarBD(sql);
        } catch (Exception e) {
            throw new Exception("Error al filtrar clientes: " + e.getMessage());
        }
    }

}
