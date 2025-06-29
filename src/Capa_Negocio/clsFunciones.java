/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Capa_Negocio;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 *
 * @autho
 */
public class clsFunciones {

    //Seguridad enciptaciones
    public static String USUARIO_INICIO_SESION;
    public static Integer ID_INICIO_SESION;

    //cod aparte
    public static String obtenerFechaActual() {
        Date fecha = new Date();
        SimpleDateFormat formatoFecha = new SimpleDateFormat("dd-MM-yyyy");

        return formatoFecha.format(fecha);
    }

    public static String convertirDate(Date fecha) {
        SimpleDateFormat formatoFecha = new SimpleDateFormat("dd-MM-yyyy");
        return formatoFecha.format(fecha);
    }
}
