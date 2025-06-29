package Capa_Negocio;

import Capa_Datos.clsJDBC;
import java.sql.ResultSet;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class clsUsuario2 {

    clsJDBC objConectar = new clsJDBC();
    String strSQL;
    ResultSet rs = null;
    Connection micon = null;
    PreparedStatement ps;

    // Constante para el salt de encriptación
    private static final String SALT_KEY = "HOTEL_SALT_2025";

    // Login seguro con encriptación MD5
    public String loginSeguro(String usu, String con) throws Exception {
        strSQL = "SELECT idempleado, nombreempleado || ' ' || apepaternoempleado || ' ' || apematernoempleado AS nombres "
                + "FROM empleado "
                + "WHERE usuarioempleado = ? AND contraseña = md5(? || ? || ?) AND estadoempleado = true";

        try {
            objConectar.conectar();
            micon = objConectar.getCon();
            ps = micon.prepareStatement(strSQL);
            ps.setString(1, usu);
            ps.setString(2, con);
            ps.setString(3, usu);
            ps.setString(4, SALT_KEY);

            rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getString("nombres");
            }
            return "";
        } catch (Exception e) {
            throw new Exception("Error al iniciar sesión: " + e.getMessage());
        } finally {
            objConectar.desconectar();
        }
    }

    // Validar vigencia del empleado (usando PreparedStatement)
    public Boolean validarVigenciaSegura(String usu) throws Exception {
        strSQL = "SELECT estadoempleado FROM empleado WHERE usuarioempleado = ?";

        try {
            objConectar.conectar();
            micon = objConectar.getCon();
            ps = micon.prepareStatement(strSQL);
            ps.setString(1, usu);

            rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getBoolean("estadoempleado");
            }
            return false;
        } catch (Exception e) {
            throw new Exception("Error al validar usuario: " + e.getMessage());
        } finally {
            objConectar.desconectar();
        }
    }

    // Verificar existencia de usuario (seguro)
    public Boolean existeUsuarioSeguro(String usu) throws Exception {
        strSQL = "SELECT COUNT(*) AS cantidad FROM empleado WHERE usuarioempleado = ?";

        try {
            objConectar.conectar();
            micon = objConectar.getCon();
            ps = micon.prepareStatement(strSQL);
            ps.setString(1, usu);

            rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt("cantidad") > 0;
            }
            return false;
        } catch (Exception e) {
            throw new Exception("Error al verificar usuario: " + e.getMessage());
        } finally {
            objConectar.desconectar();
        }
    }

    // Cambiar contraseña con encriptación
    public void cambiarClaveSegura(String usuario, String nuevaClave) throws Exception {
        strSQL = "UPDATE empleado SET contraseña = md5(? || ? || ?) WHERE usuarioempleado = ?";

        try {
            objConectar.conectar();
            micon = objConectar.getCon();
            ps = micon.prepareStatement(strSQL);
            ps.setString(1, nuevaClave);
            ps.setString(2, usuario);
            ps.setString(3, SALT_KEY);
            ps.setString(4, usuario);

            ps.executeUpdate();
        } catch (Exception e) {
            throw new Exception("Error al cambiar contraseña: " + e.getMessage());
        } finally {
            objConectar.desconectar();
        }
    }

    // Método para registrar empleado con contraseña encriptada
    public int registrarEmpleadoSeguro(int idEmpleado, int idTipoEmpleado, String nombreEmpleado,
            String apePaternoEmpleado, String apeMaternoEmpleado, String dniEmpleado,
            String usuarioEmpleado, String contrasena, boolean estadoEmpleado,
            char sexoEmpleado, String telefono, String direccion, String correo,
            String fechaRegistroEmpleado, String fechaBajaEmpleado) throws Exception {

        strSQL = "INSERT INTO empleado (idempleado, idtipoempleado, nombreempleado, apepaternoempleado, "
                + "apematernoempleado, dniempleado, usuarioempleado, contraseña, estadoempleado, "
                + "sexoempleado, telefono, direccion, correo, fecharegistroempleado, fechabajaempleado) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, md5(? || ? || ?), ?, ?, ?, ?, ?, ?, ?)";

        try {
            objConectar.conectar();
            micon = objConectar.getCon();
            ps = micon.prepareStatement(strSQL);

            ps.setInt(1, idEmpleado);
            ps.setInt(2, idTipoEmpleado);
            ps.setString(3, nombreEmpleado);
            ps.setString(4, apePaternoEmpleado);
            ps.setString(5, apeMaternoEmpleado);
            ps.setString(6, dniEmpleado);
            ps.setString(7, usuarioEmpleado);
            ps.setString(8, contrasena);
            ps.setString(9, usuarioEmpleado);
            ps.setString(10, SALT_KEY);
            ps.setBoolean(11, estadoEmpleado);
            ps.setString(12, String.valueOf(sexoEmpleado));
            ps.setString(13, telefono);
            ps.setString(14, direccion);
            ps.setString(15, correo);
            ps.setString(16, fechaRegistroEmpleado);
            ps.setString(17, fechaBajaEmpleado != null && !fechaBajaEmpleado.isEmpty() ? fechaBajaEmpleado : null);

            return ps.executeUpdate();
        } catch (Exception e) {
            throw new Exception("Error al registrar empleado: " + e.getMessage());
        } finally {
            objConectar.desconectar();
        }
    }
}
