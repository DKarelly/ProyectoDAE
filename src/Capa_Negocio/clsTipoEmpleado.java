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
 * @author LOQ
 */
public class clsTipoEmpleado {

    clsJDBC objConectar = new clsJDBC();
    String strSQL;
    ResultSet rs = null;

    public ResultSet listarTipoEmpleados() throws Exception {
        strSQL = "select * from tipo_empleado";

        try {
            rs = objConectar.ConsultarBD(strSQL);
            return rs;
        } catch (Exception e) {
            throw new Exception("Error al listar los tipo de empleados -->" + e.getMessage());
        }
    }

    public Integer obtenerCodigoTipo(String nom) throws Exception {
        strSQL = "select idTipoEmpleado from TIPO_EMPLEADO where nombreTipoEmp='" + nom + "'";
        try {
            rs = objConectar.ConsultarBD(strSQL);
            if (rs.next()) {
                return rs.getInt("idTipoEmpleado");
            }
        } catch (Exception e) {
            throw new Exception("Error al buscar el tipo de empleado --> " + e.getMessage());
        }
        return 0;
    }

    public Integer generarCodigoTipo() throws Exception {
        strSQL = "select coalesce(Max(idTipoEmpleado),0)+1 as codigo from tipo_empleado";

        try {
            rs = objConectar.ConsultarBD(strSQL);

            while (rs.next()) {
                return rs.getInt("codigo");
            }
        } catch (Exception e) {
            throw new Exception("Error al generar código de tipo de empleado -->" + e.getMessage());
        }
        return 0;
    }

    public void registrar(int cod, String nom) throws Exception {
        strSQL = "insert into tipo_empleado values(" + cod + ", '" + nom + "')";

        try {
            objConectar.ejecutarBD(strSQL);
        } catch (Exception e) {
            throw new Exception("Error al registrar un tipo de empleado -->" + e.getMessage());
        }
    }

    public ResultSet buscarTipo(int cod) throws Exception {
        strSQL = "select * from tipo_empleado where idTipoEmpleado=" + cod;
        try {
            rs = objConectar.ConsultarBD(strSQL);
            return rs;
        } catch (Exception e) {
            throw new Exception("Error al buscar un tipo de empleado -->" + e.getMessage());
        }
    }

    public int eliminarTipo(int cod) throws Exception {
        strSQL = "delete from tipo_empleado where idTipoEmpleado=" + cod;
        try {
            int rp = objConectar.ejecutarBD(strSQL);
            return rp;
        } catch (Exception e) {
            throw new Exception("Error al eliminar el tipo de empleado -->" + e.getMessage());
        }
    }

    public int modificar(int cod, String nom) throws Exception {
        strSQL = "update tipo_empleado set nombreTipoEmp='" + nom + "' where idTipoEmpleado=" + cod;

        try {
            int rp = objConectar.ejecutarBD(strSQL);
            return rp;
        } catch (Exception e) {
            throw new Exception("Error al modificar el tipo de empleado -->" + e.getMessage());
        }
    }
}
