/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package Capa_Presentacion;

import Capa_Negocio.clsEmpleado;
import Capa_Negocio.clsHabitacion;
import Capa_Negocio.clsReserva;
import java.awt.BorderLayout;
import java.awt.Graphics;
import java.awt.Image;
import java.security.Timestamp;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.sql.ResultSet;
import java.util.Calendar;
import java.util.Date;
import javax.swing.ImageIcon;
import javax.swing.JPanel;
import javax.swing.SpinnerNumberModel;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author LOQ
 */
public class jdCheck_in_out extends javax.swing.JDialog {

    /**
     * Creates new form jdCheck_in_out
     */
    clsReserva objReserva = new clsReserva();
    clsEmpleado objEmpleado = new clsEmpleado();
    SpinnerNumberModel modeloHora = new SpinnerNumberModel(12, 0, 23, 1);
    clsHabitacion objHab = new clsHabitacion();

    public jdCheck_in_out(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        // Agregar listener a la tabla
        tblReservasCliente.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                // Evitar doble ejecución al seleccionar
                if (!e.getValueIsAdjusting()) {
                    int filaSeleccionada = tblReservasCliente.getSelectedRow();
                    if (filaSeleccionada != -1) {
                        // Obtener el ID de reserva (columna 0)
                        String idReserva = tblReservasCliente.getValueAt(filaSeleccionada, 0).toString();
                        lblIDReserva.setText(idReserva);
                    }
                }
            }
        });
        
        jdcFecha.setDate(new Date());
        spnHora.setModel(modeloHora);
        FondoPanel fondo = new FondoPanel();  // Crear el fondo
        jPanel1.setLayout(new BorderLayout());  // Mantén el layout que necesites
        jPanel1.add(fondo, BorderLayout.CENTER);  // Agregar el panel de fondo dentro del panel diseñado
        jPanel1.revalidate();  // Refresca el panel
        jPanel1.repaint();     // Fuerza la actualización del fondo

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

    private void realizarCheckIn() {
        try {
            int idReserva = Integer.parseInt(lblIDReserva.getText());
            int idEmpleado = objEmpleado.idEmpleadoActivo;

            // Validar si ya se hizo Check-In para esta reserva
            if (objReserva.existeCheckInParaReserva(idReserva)) {
                JOptionPane.showMessageDialog(this, "Ya se ha registrado el Check-In para esta reserva.");
                return;
            }

            // Obtener fecha y hora ingresadas
            Date fechaDate = jdcFecha.getDate();
            int horaEntera = (int) spnHora.getValue();

            if (fechaDate == null) {
                JOptionPane.showMessageDialog(this, "Debe seleccionar una fecha.");
                return;
            }

            if (horaEntera < 0 || horaEntera > 23) {
                JOptionPane.showMessageDialog(this, "La hora seleccionada no es válida (debe estar entre 0 y 23).");
                return;
            }

            java.sql.Date fechaIngresada = new java.sql.Date(fechaDate.getTime());
            java.sql.Time horaIngresada = java.sql.Time.valueOf(String.format("%02d:00:00", horaEntera));

            // Obtener fecha y hora reales desde la base de datos para esa reserva
            ResultSet rs = objReserva.obtenerFechaHoraReserva(idReserva);

            if (rs.next()) {
                java.sql.Date fechaReserva = rs.getDate("fechaReserva");
                java.sql.Time horaReserva = rs.getTime("horaReserva");

                // Convertir fechaReserva y horaReserva a Calendar para comparar parte por parte
                Calendar calFechaReserva = Calendar.getInstance();
                calFechaReserva.setTime(fechaReserva);

                Calendar calFechaIngresada = Calendar.getInstance();
                calFechaIngresada.setTime(fechaIngresada);

                // Comparar año, mes, día
                boolean fechaIgual
                        = calFechaReserva.get(Calendar.YEAR) == calFechaIngresada.get(Calendar.YEAR)
                        && calFechaReserva.get(Calendar.MONTH) == calFechaIngresada.get(Calendar.MONTH)
                        && calFechaReserva.get(Calendar.DAY_OF_MONTH) == calFechaIngresada.get(Calendar.DAY_OF_MONTH);

                // Comparar solo la hora (ignorar minutos y segundos)
                int horaReservaEntera = horaReserva.toLocalTime().getHour();
                boolean horaIgual = horaReservaEntera == horaEntera;

                if (!fechaIgual || !horaIgual) {
                    JOptionPane.showMessageDialog(this, "La fecha y hora deben coincidir exactamente con la de la reserva.\n"
                            + "Fecha esperada: " + fechaReserva + " a las " + horaReserva.toString().substring(0, 5));
                    return;
                }

            }

            // Obtener ID de habitación asociado a la reserva
            int idHabitacion = objReserva.obtenerIdHabitacionPorReserva(idReserva);

            // Registrar el check-in
            objReserva.registrarCheckIn(idEmpleado, idHabitacion, idReserva, fechaIngresada, horaIngresada);
            JOptionPane.showMessageDialog(this, "Check-In registrado correctamente.");
            objHab.actualizarEstadoHabitacion(idHabitacion, "O");
            limpiarControles();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error en Check-In: " + e.getMessage());
        }
    }

    private void realizarCheckOut() {
        try {
            int idReserva = Integer.parseInt(lblIDReserva.getText());
            int idEmpleado = objEmpleado.idEmpleadoActivo;

            // Validar existencia de check-in
            if (!objReserva.existeCheckInParaReserva(idReserva)) {
                JOptionPane.showMessageDialog(this, "No se puede registrar Check-Out porque aún no se ha hecho Check-In.");
                return;
            }

            // Validar si ya se hizo Check-Out
            if (objReserva.existeCheckOutParaReserva(idReserva)) {
                JOptionPane.showMessageDialog(this, "Ya se ha registrado el Check-Out para esta reserva.");
                return;
            }

            // Obtener fecha y hora seleccionadas
            Date fechaDate = jdcFecha.getDate();
            int horaEntera = (int) spnHora.getValue();

            if (fechaDate == null) {
                JOptionPane.showMessageDialog(this, "Debe seleccionar una fecha.");
                return;
            }

            if (horaEntera < 0 || horaEntera > 23) {
                JOptionPane.showMessageDialog(this, "La hora seleccionada no es válida.");
                return;
            }

            java.sql.Date fechaSalida = new java.sql.Date(fechaDate.getTime());
            java.sql.Time horaSalida = java.sql.Time.valueOf(String.format("%02d:00:00", horaEntera));

            

            // Obtener ID check-in
            int idCheckIn = objReserva.obtenerIdCheckInPorReserva(idReserva);

            // Registrar el check-out
            objReserva.registrarCheckOut(idCheckIn, idEmpleado, fechaSalida, horaSalida);

            // Liberar habitación
            int idHabitacion = objReserva.obtenerIdHabitacionPorReservita(idReserva);
            objHab.actualizarEstadoHabitacion(idHabitacion, "D");
            limpiarControles();
            

            JOptionPane.showMessageDialog(this, "Check-Out registrado correctamente.");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error en Check-Out: " + e.getMessage());
        }
    }

    public void setDatosCliente(int id, String tipo, String nombre, String tipoDoc, String nroDoc) {
        lblCodigoCliente.setText(String.valueOf(id));
        lblTipoPersona.setText(tipo);
        lblNombreCliente.setText(nombre);
        lblTipoDocumento.setText(tipoDoc);
        lblNumeroDocumento.setText(nroDoc);
        listarReservasPorDocumento(nroDoc);

    }

    private void listarReservasPorDocumento(String nroDoc) {
        ResultSet rs = null;
        DefaultTableModel modelo = new DefaultTableModel();

        modelo.addColumn("ID Reserva");
        modelo.addColumn("Fecha Reserva");
        modelo.addColumn("Hora Reserva");
        modelo.addColumn("Precio Reserva");

        tblReservasCliente.setModel(modelo);

        try {
            rs = objReserva.listarReservasPorDocumento(nroDoc);

            while (rs.next()) {
                Object[] fila = {
                    rs.getInt("idReserva"),
                    rs.getDate("fechaReserva"),
                    rs.getString("horaReserva"),
                    rs.getDouble("precioPorReserva")
                };
                modelo.addRow(fila);
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al listar reservas: " + e.getMessage());
        }
    }

    private void limpiarControles() {
        // Limpiar etiquetas de cliente
        lblCodigoCliente.setText("");
        lblTipoPersona.setText("");
        lblNombreCliente.setText("");
        lblTipoDocumento.setText("");
        lblNumeroDocumento.setText("");

        // Limpiar selección de reserva
        lblIDReserva.setText("");

        // Limpiar la fecha del calendario
        jdcFecha.setDate(new Date());

        // Reiniciar hora del spinner a 0
        spnHora.setModel(modeloHora);

        // Limpiar tabla de reservas
        DefaultTableModel modelo = (DefaultTableModel) tblReservasCliente.getModel();
        modelo.setRowCount(0); // elimina todas las filas

        // Quitar selección de tabla (opcional)
        tblReservasCliente.clearSelection();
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
        jPanel3 = new javax.swing.JPanel();
        jLabel10 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        lblCodigoCliente = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        lblTipoPersona = new javax.swing.JLabel();
        lblNombreCliente = new javax.swing.JLabel();
        lblTipoDocumento = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        lblNumeroDocumento = new javax.swing.JLabel();
        bElegir = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        tblReservasCliente = new javax.swing.JTable();
        jPanel4 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        lblIDReserva = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        spnHora = new javax.swing.JSpinner();
        jdcFecha = new com.toedter.calendar.JDateChooser();
        btnAñadir1 = new javax.swing.JButton();
        btnQuitar1 = new javax.swing.JButton();
        jLabel23 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jLabel9.setFont(new java.awt.Font("Berlin Sans FB Demi", 1, 48)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jLabel9.setText("Check In / Check Out");

        jPanel3.setBackground(new java.awt.Color(241, 245, 247));

        jLabel10.setFont(new java.awt.Font("Berlin Sans FB Demi", 1, 24)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(61, 76, 84));
        jLabel10.setText("Cliente");

        jLabel1.setFont(new java.awt.Font("Century Gothic", 0, 14)); // NOI18N
        jLabel1.setText("Codigo: ");

        jLabel15.setFont(new java.awt.Font("Century Gothic", 0, 14)); // NOI18N
        jLabel15.setText("Nombre:");

        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/RECURSOS/kyc.png"))); // NOI18N

        jLabel8.setFont(new java.awt.Font("Century Gothic", 0, 14)); // NOI18N
        jLabel8.setText("Tipo doc:");

        lblCodigoCliente.setFont(new java.awt.Font("Century Gothic", 0, 14)); // NOI18N
        lblCodigoCliente.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel12.setFont(new java.awt.Font("Century Gothic", 0, 14)); // NOI18N
        jLabel12.setText("Tipo Persona:");

        lblTipoPersona.setFont(new java.awt.Font("Century Gothic", 0, 14)); // NOI18N
        lblTipoPersona.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        lblNombreCliente.setFont(new java.awt.Font("Century Gothic", 0, 14)); // NOI18N
        lblNombreCliente.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        lblTipoDocumento.setFont(new java.awt.Font("Century Gothic", 0, 14)); // NOI18N
        lblTipoDocumento.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel16.setFont(new java.awt.Font("Century Gothic", 0, 14)); // NOI18N
        jLabel16.setText("Nro Doc:");

        lblNumeroDocumento.setFont(new java.awt.Font("Century Gothic", 0, 14)); // NOI18N
        lblNumeroDocumento.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        bElegir.setBackground(new java.awt.Color(161, 193, 210));
        bElegir.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        bElegir.setForeground(new java.awt.Color(255, 255, 255));
        bElegir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/RECURSOS/eleccion.png"))); // NOI18N
        bElegir.setText("Elegir");
        bElegir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bElegirActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jLabel7)
                        .addGap(20, 20, 20)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel1)
                            .addComponent(jLabel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel15, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(20, 20, 20)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(lblTipoDocumento, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel16)
                                .addGap(18, 18, 18)
                                .addComponent(lblNumeroDocumento, javax.swing.GroupLayout.PREFERRED_SIZE, 118, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(lblCodigoCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(28, 28, 28)
                                .addComponent(jLabel12)
                                .addGap(18, 18, 18)
                                .addComponent(lblTipoPersona, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addComponent(lblNombreCliente, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addComponent(jLabel10, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addComponent(bElegir, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(22, 22, 22))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addComponent(jLabel10)
                        .addGap(20, 20, 20)
                        .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(67, 67, 67)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(lblCodigoCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(lblTipoPersona, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(20, 20, 20)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel15)
                            .addComponent(lblNombreCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(bElegir, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(9, 9, 9)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel8)
                            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(lblNumeroDocumento, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel16, javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(lblTipoDocumento, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addGap(20, 20, 20))
        );

        jPanel2.setBackground(new java.awt.Color(241, 245, 247));

        tblReservasCliente.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        jScrollPane3.setViewportView(tblReservasCliente);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 660, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(26, Short.MAX_VALUE)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(21, 21, 21))
        );

        jPanel4.setBackground(new java.awt.Color(241, 245, 247));

        jLabel2.setBackground(new java.awt.Color(61, 76, 84));
        jLabel2.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(61, 76, 84));
        jLabel2.setText("ID Reserva:");

        lblIDReserva.setFont(new java.awt.Font("Century Gothic", 0, 14)); // NOI18N
        lblIDReserva.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel21.setBackground(new java.awt.Color(61, 76, 84));
        jLabel21.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        jLabel21.setForeground(new java.awt.Color(61, 76, 84));
        jLabel21.setText("Hora:");

        jLabel22.setBackground(new java.awt.Color(61, 76, 84));
        jLabel22.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        jLabel22.setForeground(new java.awt.Color(61, 76, 84));
        jLabel22.setText("Fecha Registro:");

        btnAñadir1.setBackground(new java.awt.Color(161, 193, 210));
        btnAñadir1.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        btnAñadir1.setForeground(new java.awt.Color(255, 255, 255));
        btnAñadir1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/RECURSOS/add.png"))); // NOI18N
        btnAñadir1.setText("Check In");
        btnAñadir1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAñadir1ActionPerformed(evt);
            }
        });

        btnQuitar1.setBackground(new java.awt.Color(161, 193, 210));
        btnQuitar1.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        btnQuitar1.setForeground(new java.awt.Color(255, 255, 255));
        btnQuitar1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/RECURSOS/darBaja.png"))); // NOI18N
        btnQuitar1.setText("Check Out");
        btnQuitar1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnQuitar1ActionPerformed(evt);
            }
        });

        jLabel23.setFont(new java.awt.Font("Century Gothic", 0, 14)); // NOI18N
        jLabel23.setText(":00");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(31, 31, 31)
                .addComponent(jLabel2)
                .addGap(18, 18, 18)
                .addComponent(lblIDReserva, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(43, 43, 43)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel22, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel21, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(26, 26, 26)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jdcFecha, javax.swing.GroupLayout.PREFERRED_SIZE, 146, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addComponent(spnHora, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel23)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnAñadir1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnQuitar1, javax.swing.GroupLayout.Alignment.TRAILING))
                .addGap(15, 15, 15))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(50, 50, 50)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(lblIDReserva, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addContainerGap(28, Short.MAX_VALUE)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel21, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(spnHora, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnAñadir1)
                    .addComponent(jLabel23, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel22, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jdcFecha, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnQuitar1))
                .addGap(27, 27, 27))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 488, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(20, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(jLabel9)
                .addGap(27, 27, 27)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(23, Short.MAX_VALUE))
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

    private void bElegirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bElegirActionPerformed
        jdAñadirCliente1 ventana = new jdAñadirCliente1(null, true);
        ventana.setFormularioPrincipal(this);
        ventana.setLocationRelativeTo(this);
        ventana.setVisible(true);
    }//GEN-LAST:event_bElegirActionPerformed

    private void btnAñadir1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAñadir1ActionPerformed
        realizarCheckIn();

    }//GEN-LAST:event_btnAñadir1ActionPerformed

    private void btnQuitar1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnQuitar1ActionPerformed
        realizarCheckOut();

    }//GEN-LAST:event_btnQuitar1ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton bElegir;
    private javax.swing.JButton btnAñadir1;
    private javax.swing.JButton btnQuitar1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane3;
    private com.toedter.calendar.JDateChooser jdcFecha;
    private javax.swing.JLabel lblCodigoCliente;
    private javax.swing.JLabel lblIDReserva;
    private javax.swing.JLabel lblNombreCliente;
    private javax.swing.JLabel lblNumeroDocumento;
    private javax.swing.JLabel lblTipoDocumento;
    private javax.swing.JLabel lblTipoPersona;
    private javax.swing.JSpinner spnHora;
    private javax.swing.JTable tblReservasCliente;
    // End of variables declaration//GEN-END:variables
}
