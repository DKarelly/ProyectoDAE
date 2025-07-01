package Capa_Negocio;

import Capa_Datos.clsJDBC;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class clsComprobante {

        clsJDBC objConectar = new clsJDBC();
    String strSQL;
    ResultSet rs = null;
    Connection con = null;
    Statement sent;

    // Método para listar todos los comprobantes de venta
    public ResultSet listarComprobantes() throws Exception {
        strSQL = "SELECT * FROM public.comprobante_venta ORDER BY fechahoracomprobante DESC";
        try {
            rs = objConectar.ConsultarBD(strSQL);
            return rs;
        } catch (Exception e) {
            throw new Exception("Error al listar comprobantes: " + e.getMessage());
        }
    }

    // Método para buscar un comprobante por su ID
    public ResultSet buscarComprobante(int idComprobante) throws Exception {
        strSQL = "SELECT * FROM public.comprobante_venta WHERE idcomprobante = " + idComprobante;
        try {
            rs = objConectar.ConsultarBD(strSQL);
            return rs;
        } catch (Exception e) {
            throw new Exception("Error al buscar comprobante: " + e.getMessage());
        }
    }

    // Método para obtener el ID del último comprobante generado
    public int obtenerUltimoIdComprobante() throws Exception {
        strSQL = "SELECT COALESCE(MAX(idcomprobante), 0) AS ultimo FROM public.comprobante_venta";
        try {
            rs = objConectar.ConsultarBD(strSQL);
            if (rs.next()) {
                return rs.getInt("ultimo");
            } else {
                return 0; // En caso de que no haya ningún comprobante todavía
            }
        } catch (Exception e) {
            throw new Exception("Error al obtener el ID del último comprobante: " + e.getMessage());
        }
    }

    // *** NUEVO MÉTODO: Eliminar un comprobante ***
    // ADVERTENCIA: Usar con extrema precaución. La eliminación directa de comprobantes
    // no es una práctica contable estándar. Considera "anular" o "dar de baja"
    // cambiando su estado en lugar de eliminar, si la tabla tuviera un campo de estado.
    public void eliminarComprobante(int idComprobante) throws Exception {
        strSQL = "DELETE FROM public.comprobante_venta WHERE idcomprobante = " + idComprobante;
        try {
            objConectar.ejecutarBD(strSQL);
        } catch (Exception e) {
            throw new Exception("Error al eliminar el comprobante: " + e.getMessage());
        }
    }

  

}
