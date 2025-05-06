//
package Capa_Presentacion;

/**
 *
 * @author User
 */
public class ProyectoHotel {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        jdIniciarSesion login = new jdIniciarSesion(null, true); // true = modal
        login.setLocationRelativeTo(null); // Centrar
        login.setVisible(true);

    }

}
