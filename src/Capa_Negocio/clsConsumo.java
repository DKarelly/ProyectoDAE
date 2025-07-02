package Capa_Negocio;

import Capa_Datos.clsJDBC;
import java.sql.*;
import javax.swing.JTable;

/**
 *
 * @author Gabriel
 */
public class clsConsumo {

    clsJDBC objConectar = new clsJDBC();
    String strSQL;
    ResultSet rs = null;
    Connection con = null;
    Statement sent;

    public void registrarDetalleConsumo(int idCheckIn, int idEmpleado, JTable tablaServicios) throws Exception {
        try {
            objConectar.conectar();
            con = objConectar.getCon();
            con.setAutoCommit(false);
            sent = con.createStatement();

            int filas = tablaServicios.getRowCount();

            for (int i = 0; i < filas; i++) {
                int idServicio = Integer.parseInt(tablaServicios.getValueAt(i, 0).toString());
                Double total = Double.parseDouble(tablaServicios.getValueAt(i, 5).toString());
                int cantidad = Integer.parseInt(tablaServicios.getValueAt(i, 3).toString());

                strSQL = "INSERT INTO DETALLE_CONSUMO (idEmpleado, idServicio, idCheckIn, cantidad, costoTotalServicio) "
                        + "VALUES (" + idEmpleado + ", " + idServicio + ", " + idCheckIn + ", " + cantidad + ", " + total + ")";
                sent.executeUpdate(strSQL);
            }

            con.commit();
        } catch (Exception e) {
            con.rollback();
            throw new Exception("Error al registrar detalle de consumo: " + e.getMessage());
        } finally {
            objConectar.desconectar();
        }
    }

}
