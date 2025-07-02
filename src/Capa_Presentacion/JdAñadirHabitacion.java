/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package Capa_Presentacion;

import Capa_Negocio.clsHabitacion;
import java.awt.BorderLayout;
import java.awt.Graphics;
import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.table.DefaultTableModel;
import java.sql.ResultSet;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author LOQ
 */
public class JdAñadirHabitacion extends javax.swing.JDialog {

    /**
     * Creates new form JdAñadirHabitacion
     */
    clsHabitacion objHab = new clsHabitacion();
    private jdTransReserva formularioPrincipal;

    public JdAñadirHabitacion(java.awt.Frame parent, boolean modal, jdTransReserva formularioPrincipal) {
        super(parent, modal);
        initComponents();
        this.formularioPrincipal = formularioPrincipal;
        FondoPanel fondo = new FondoPanel();  // Crear el fondo
        jPanel1.setLayout(new BorderLayout());  // Mantén el layout que necesites
        jPanel1.add(fondo, BorderLayout.CENTER);  // Agregar el panel de fondo dentro del panel diseñado
        jPanel1.revalidate();  // Refresca el panel
        jPanel1.repaint();     // Fuerza la actualización del fondo
        setTitle("Menú - Añadir habitación");
        listarHabitaciones();
    }

    public class FondoPanel extends JPanel {

        private Image imagen;

        public FondoPanel() {
            // Ruta de la imagen (puedes ajustarla según tu directorio)
            imagen = new ImageIcon(getClass().getResource("/RECURSOS/degradadoplomoCCC.png")).getImage();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            // Dibujar la imagen en el panel, ajustada al tamaño del panel
            g.drawImage(imagen, 0, 0, getWidth(), getHeight(), this);
        }
    }

    private void listarHabitaciones() {
        ResultSet rsHab = null;
        DefaultTableModel modelo = new DefaultTableModel();

        modelo.addColumn("CÓDIGO");
        modelo.addColumn("TIPO");
        modelo.addColumn("DESCRIPCIÓN");
        modelo.addColumn("PRECIO");
        modelo.addColumn("ESTADO");

        try {
            rsHab = objHab.listarHabitacion2(); // ← Usa tu clase correspondiente aquí

            while (rsHab.next()) {
                String estadoLetra = rsHab.getString("estadoHabitacion");
                String estado = "";

                if (estadoLetra.equalsIgnoreCase("D")) {
                    estado = "Disponible";
                } else if (estadoLetra.equalsIgnoreCase("O")) {
                    estado = "Ocupada";
                } else if (estadoLetra.equalsIgnoreCase("M")) {
                    estado = "Mantenimiento";
                } else if (estadoLetra.equalsIgnoreCase("L")) {
                    estado = "Limpieza";
                } else {
                    estado = "Reservada";
                }

                modelo.addRow(new Object[]{
                    rsHab.getInt("idHabitacion"),
                    rsHab.getString("nombreTipoHab"),
                    rsHab.getString("descripcionTipoHab"),
                    rsHab.getDouble("precioTipoHab"),
                    estado
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al listar habitaciones: " + e.getMessage());
        }

        tblHabitaciones.setModel(modelo);
    }

    private void filtrarHabitaciones(String texto) {
        ResultSet rsHab = null;
        DefaultTableModel modelo = new DefaultTableModel();

        modelo.addColumn("CÓDIGO");
        modelo.addColumn("TIPO");
        modelo.addColumn("DESCRIPCIÓN");
        modelo.addColumn("PRECIO");
        modelo.addColumn("ESTADO");

        try {
            rsHab = objHab.filtrarHabitacionesPorNombre(texto); // usa tu clase DAO

            while (rsHab.next()) {
                String estadoLetra = rsHab.getString("estadoHabitacion");
                String estado = switch (estadoLetra.toUpperCase()) {
                    case "D" ->
                        "Disponible";
                    case "O" ->
                        "Ocupada";
                    case "M" ->
                        "Mantenimiento";
                    case "L" ->
                        "Limpieza";
                    default ->
                        "Desconocido";
                };

                modelo.addRow(new Object[]{
                    rsHab.getInt("idHabitacion"),
                    rsHab.getString("nombreTipoHab"),
                    rsHab.getString("descripcionTipoHab"),
                    rsHab.getDouble("precioTipoHab"),
                    estado
                });
            }

            tblHabitaciones.setModel(modelo);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al filtrar habitaciones: " + e.getMessage());
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        txtBuscarHabitacion = new javax.swing.JTextField();
        jPanel3 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblHabitaciones = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jLabel9.setFont(new java.awt.Font("Berlin Sans FB Demi", 1, 36)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jLabel9.setText("Añadir habitación");

        jPanel2.setBackground(new java.awt.Color(241, 245, 247));

        jLabel1.setText("Nombre habitación:");

        txtBuscarHabitacion.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtBuscarHabitacionKeyReleased(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addComponent(txtBuscarHabitacion, javax.swing.GroupLayout.PREFERRED_SIZE, 293, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(11, 11, 11)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txtBuscarHabitacion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(15, Short.MAX_VALUE))
        );

        jPanel3.setBackground(new java.awt.Color(241, 245, 247));

        tblHabitaciones.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblHabitacionesMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblHabitaciones);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 427, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(20, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 318, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(32, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 337, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(8, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jLabel9)
                .addGap(18, 18, 18)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(15, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void tblHabitacionesMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblHabitacionesMouseClicked
        // TODO add your handling code here:
        int fila = tblHabitaciones.getSelectedRow();

        if (fila != -1) {
            String estado = tblHabitaciones.getValueAt(fila, 4).toString();

            if (!estado.equalsIgnoreCase("Disponible")) {
                JOptionPane.showMessageDialog(this, "Solo puedes seleccionar habitaciones disponibles.", "Estado no válido", JOptionPane.WARNING_MESSAGE);
                return;
            }

            int id = Integer.parseInt(tblHabitaciones.getValueAt(fila, 0).toString());
            String tipo = tblHabitaciones.getValueAt(fila, 1).toString();
            double precio = Double.parseDouble(tblHabitaciones.getValueAt(fila, 3).toString());

            int confirmacion = JOptionPane.showConfirmDialog(
                    this,
                    "¿Deseas agregar esta habitación?",
                    "Confirmación",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirmacion == JOptionPane.YES_OPTION) {
                try {
                    formularioPrincipal.agregarHabitacionATabla(id, tipo, precio);
                } catch (Exception ex) {
                    Logger.getLogger(JdAñadirHabitacion.class.getName()).log(Level.SEVERE, null, ex);
                }
                this.dispose(); // cerrar ventana después de agregar
            }
        }
    }//GEN-LAST:event_tblHabitacionesMouseClicked

    private void txtBuscarHabitacionKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtBuscarHabitacionKeyReleased
        // TODO add your handling code here:
        filtrarHabitaciones(txtBuscarHabitacion.getText());
    }//GEN-LAST:event_txtBuscarHabitacionKeyReleased

    /**
     * @param args the command line arguments
     */

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblHabitaciones;
    private javax.swing.JTextField txtBuscarHabitacion;
    // End of variables declaration//GEN-END:variables
}
