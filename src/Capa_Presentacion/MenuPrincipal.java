/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Capa_Presentacion;

import javax.swing.Timer;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

/**
 *
 * @author User
 */
public class MenuPrincipal extends javax.swing.JFrame {

    /**
     * Creates new form MenuPrincipal
     */
    public MenuPrincipal() {
        initComponents();
        setExtendedState(MAXIMIZED_BOTH);
        menu.setVisible(true);
        btnAbrirMenu.setVisible(false);

        iniciarReloj();
        /*menu.setLayout(null);
        jPanel2.setLayout(null);         
        btnAbrirMenu.setBounds(10, 100, 50, 30);   
        
        // Estado inicial
         */
    }

    public void iniciarReloj() {
        // Formato de hora (12 horas con AM/PM) y formato de fecha
        DateTimeFormatter formatoHora = DateTimeFormatter.ofPattern("hh:mm a");
        DateTimeFormatter formatoFecha = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        Timer timer = new Timer(1000, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                LocalDateTime ahora = LocalDateTime.now();
                lblHora.setText(ahora.format(formatoHora));
                lblFecha.setText(ahora.format(formatoFecha));
            }
        });

        timer.start();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        jMenuBar2 = new javax.swing.JMenuBar();
        jMenu5 = new javax.swing.JMenu();
        jMenu6 = new javax.swing.JMenu();
        jPanel2 = new javax.swing.JPanel();
        menu = new javax.swing.JPanel();
        jButton1 = new javax.swing.JButton();
        btnCliente = new javax.swing.JButton();
        btnReserva = new javax.swing.JButton();
        btnServicio = new javax.swing.JButton();
        btnHabitacion = new javax.swing.JButton();
        btnEmpleado = new javax.swing.JButton();
        btnCerrarMenu = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        panelFechaHora = new javax.swing.JPanel();
        lblFecha = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        lblHora = new javax.swing.JTextField();
        btnAbrirMenu = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txtUsuario = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        txtUsuario1 = new javax.swing.JTextField();
        jMenuBar1 = new javax.swing.JMenuBar();
        jMenu3 = new javax.swing.JMenu();
        mnuIniciarSesion = new javax.swing.JMenuItem();
        mnuCambiarUsuario = new javax.swing.JMenuItem();
        mnuCambiarContraseña = new javax.swing.JMenuItem();
        mnuCerrarSesison = new javax.swing.JMenuItem();
        jMenu4 = new javax.swing.JMenu();
        jMenu7 = new javax.swing.JMenu();
        mnuMantCliente = new javax.swing.JMenuItem();
        jMenuItem1 = new javax.swing.JMenuItem();
        mnuMantEmpleado = new javax.swing.JMenuItem();
        mnuTipoEmpleado = new javax.swing.JMenuItem();
        mnuMantHabitacion = new javax.swing.JMenuItem();
        mnuMantTipoHabitacion = new javax.swing.JMenuItem();
        jMenu2 = new javax.swing.JMenu();
        jMenu1 = new javax.swing.JMenu();

        jMenu5.setText("File");
        jMenuBar2.add(jMenu5);

        jMenu6.setText("Edit");
        jMenuBar2.add(jMenu6);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("MENU PRINCIPAL HOTEL ROYAL MIRAGE");
        setMinimumSize(new java.awt.Dimension(1300, 800));
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));

        menu.setBackground(new java.awt.Color(29, 34, 51));
        menu.setToolTipText("");

        jButton1.setBackground(new java.awt.Color(244, 183, 0));
        jButton1.setFont(new java.awt.Font("Segoe UI Black", 0, 14)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("SALIR");
        jButton1.setBorder(null);
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        btnCliente.setText("CLIENTE");
        btnCliente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnClienteActionPerformed(evt);
            }
        });

        btnReserva.setText("RESERVA");
        btnReserva.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnReservaActionPerformed(evt);
            }
        });

        btnServicio.setText("SERVICIO");

        btnHabitacion.setText("HABITACION");
        btnHabitacion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHabitacionActionPerformed(evt);
            }
        });

        btnEmpleado.setText("EMPLEADO");

        btnCerrarMenu.setText("X");
        btnCerrarMenu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCerrarMenuActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout menuLayout = new javax.swing.GroupLayout(menu);
        menu.setLayout(menuLayout);
        menuLayout.setHorizontalGroup(
            menuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(menuLayout.createSequentialGroup()
                .addGroup(menuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(menuLayout.createSequentialGroup()
                        .addGap(74, 74, 74)
                        .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(menuLayout.createSequentialGroup()
                        .addGap(14, 14, 14)
                        .addGroup(menuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnCliente, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnReserva, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnServicio, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnHabitacion, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnEmpleado, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnCerrarMenu, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(16, Short.MAX_VALUE))
        );
        menuLayout.setVerticalGroup(
            menuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(menuLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(btnCerrarMenu)
                .addGap(39, 39, 39)
                .addComponent(btnCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnReserva, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnServicio, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnHabitacion, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnEmpleado, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(51, 51, 51)
                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(110, Short.MAX_VALUE))
        );

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/RECURSOS/IMAGEN.png"))); // NOI18N

        panelFechaHora.setBackground(new java.awt.Color(255, 255, 255));
        panelFechaHora.setLayout(new java.awt.GridBagLayout());

        lblFecha.setEditable(false);
        lblFecha.setBackground(new java.awt.Color(255, 255, 255));
        lblFecha.setFont(new java.awt.Font("Segoe UI Black", 1, 14)); // NOI18N
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.ipadx = 92;
        gridBagConstraints.ipady = 13;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(13, 18, 0, 0);
        panelFechaHora.add(lblFecha, gridBagConstraints);

        jLabel4.setFont(new java.awt.Font("Segoe UI Black", 1, 14)); // NOI18N
        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/RECURSOS/fecha.png"))); // NOI18N
        jLabel4.setText("FECHA");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.gridheight = 3;
        gridBagConstraints.ipady = -13;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(6, 19, 0, 0);
        panelFechaHora.add(jLabel4, gridBagConstraints);

        jLabel5.setFont(new java.awt.Font("Segoe UI Black", 1, 14)); // NOI18N
        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/RECURSOS/hora.png"))); // NOI18N
        jLabel5.setText("HORA");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.gridheight = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(8, 79, 0, 0);
        panelFechaHora.add(jLabel5, gridBagConstraints);

        lblHora.setEditable(false);
        lblHora.setBackground(new java.awt.Color(255, 255, 255));
        lblHora.setFont(new java.awt.Font("Segoe UI Black", 1, 14)); // NOI18N
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 3;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.ipadx = 92;
        gridBagConstraints.ipady = 13;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(13, 18, 0, 13);
        panelFechaHora.add(lblHora, gridBagConstraints);

        btnAbrirMenu.setText("☰");
        btnAbrirMenu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAbrirMenuActionPerformed(evt);
            }
        });

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/RECURSOS/usuario.png"))); // NOI18N
        jPanel3.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, -1, -1));

        jLabel3.setBackground(new java.awt.Color(255, 255, 255));
        jLabel3.setFont(new java.awt.Font("SimSun-ExtG", 1, 24)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(244, 183, 0));
        jLabel3.setText("EMPLEADO:");
        jPanel3.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 20, -1, 20));

        txtUsuario.setEditable(false);
        jPanel3.add(txtUsuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 50, 250, 30));

        jLabel6.setBackground(new java.awt.Color(255, 255, 255));
        jLabel6.setFont(new java.awt.Font("SimSun-ExtG", 1, 24)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(244, 183, 0));
        jLabel6.setText("CARGO:");
        jPanel3.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 20, -1, 20));

        txtUsuario1.setEditable(false);
        jPanel3.add(txtUsuario1, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 50, 250, 30));

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(menu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(btnAbrirMenu, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(panelFechaHora, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, 749, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 126, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(jLabel1)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(menu, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(panelFechaHora, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(18, 18, 18)
                                .addComponent(btnAbrirMenu)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap())))
        );

        jMenu3.setText("Login");
        jMenu3.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N

        mnuIniciarSesion.setFont(new java.awt.Font("Nirmala UI Semilight", 0, 14)); // NOI18N
        mnuIniciarSesion.setIcon(new javax.swing.ImageIcon(getClass().getResource("/RECURSOS/login_peque.png"))); // NOI18N
        mnuIniciarSesion.setText("Iniciar Sesión");
        mnuIniciarSesion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuIniciarSesionActionPerformed(evt);
            }
        });
        jMenu3.add(mnuIniciarSesion);

        mnuCambiarUsuario.setFont(new java.awt.Font("Nirmala UI Semilight", 0, 14)); // NOI18N
        mnuCambiarUsuario.setIcon(new javax.swing.ImageIcon(getClass().getResource("/RECURSOS/cambiar_peque.png"))); // NOI18N
        mnuCambiarUsuario.setText("Cambiar Usuario");
        jMenu3.add(mnuCambiarUsuario);

        mnuCambiarContraseña.setFont(new java.awt.Font("Nirmala UI Semilight", 0, 14)); // NOI18N
        mnuCambiarContraseña.setIcon(new javax.swing.ImageIcon(getClass().getResource("/RECURSOS/cambiar contraseña_peque.png"))); // NOI18N
        mnuCambiarContraseña.setText("Cambiar Contraseña");
        jMenu3.add(mnuCambiarContraseña);

        mnuCerrarSesison.setFont(new java.awt.Font("Nirmala UI Semilight", 0, 14)); // NOI18N
        mnuCerrarSesison.setIcon(new javax.swing.ImageIcon(getClass().getResource("/RECURSOS/cerrar-sesion_ peque.png"))); // NOI18N
        mnuCerrarSesison.setText("Cerrar Sesion");
        mnuCerrarSesison.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuCerrarSesisonActionPerformed(evt);
            }
        });
        jMenu3.add(mnuCerrarSesison);

        jMenuBar1.add(jMenu3);

        jMenu4.setText("Mantenimiento");
        jMenu4.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N

        jMenu7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/RECURSOS/clientemenu.png"))); // NOI18N
        jMenu7.setText("Cliente");
        jMenu7.setFont(new java.awt.Font("Nirmala UI Semilight", 0, 14)); // NOI18N

        mnuMantCliente.setFont(new java.awt.Font("Nirmala UI Semilight", 0, 14)); // NOI18N
        mnuMantCliente.setIcon(new javax.swing.ImageIcon(getClass().getResource("/RECURSOS/cliente.png"))); // NOI18N
        mnuMantCliente.setText("Cliente");
        jMenu7.add(mnuMantCliente);

        jMenuItem1.setFont(new java.awt.Font("Nirmala UI Semilight", 0, 14)); // NOI18N
        jMenuItem1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/RECURSOS/empresa.png"))); // NOI18N
        jMenuItem1.setText("Empresa");
        jMenu7.add(jMenuItem1);

        jMenu4.add(jMenu7);

        mnuMantEmpleado.setFont(new java.awt.Font("Nirmala UI Semilight", 0, 14)); // NOI18N
        mnuMantEmpleado.setIcon(new javax.swing.ImageIcon(getClass().getResource("/RECURSOS/empleado.png"))); // NOI18N
        mnuMantEmpleado.setText("Empleado");
        mnuMantEmpleado.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuMantEmpleadoActionPerformed(evt);
            }
        });
        jMenu4.add(mnuMantEmpleado);

        mnuTipoEmpleado.setIcon(new javax.swing.ImageIcon(getClass().getResource("/RECURSOS/empleados.png"))); // NOI18N
        mnuTipoEmpleado.setText("Tipo Empleado");
        mnuTipoEmpleado.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuTipoEmpleadoActionPerformed(evt);
            }
        });
        jMenu4.add(mnuTipoEmpleado);

        mnuMantHabitacion.setFont(new java.awt.Font("Nirmala UI Semilight", 0, 14)); // NOI18N
        mnuMantHabitacion.setIcon(new javax.swing.ImageIcon(getClass().getResource("/RECURSOS/habitacion.png"))); // NOI18N
        mnuMantHabitacion.setText("Habitación");
        mnuMantHabitacion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuMantHabitacionActionPerformed(evt);
            }
        });
        jMenu4.add(mnuMantHabitacion);

        mnuMantTipoHabitacion.setFont(new java.awt.Font("Nirmala UI Semilight", 0, 14)); // NOI18N
        mnuMantTipoHabitacion.setIcon(new javax.swing.ImageIcon(getClass().getResource("/RECURSOS/tipohabi.png"))); // NOI18N
        mnuMantTipoHabitacion.setText("Tipo Habitación");
        mnuMantTipoHabitacion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuMantTipoHabitacionActionPerformed(evt);
            }
        });
        jMenu4.add(mnuMantTipoHabitacion);

        jMenuBar1.add(jMenu4);

        jMenu2.setText("Edit");
        jMenuBar1.add(jMenu2);

        jMenu1.setText("File");
        jMenuBar1.add(jMenu1);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnHabitacionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHabitacionActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnHabitacionActionPerformed

    private void btnReservaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnReservaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnReservaActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
        System.exit(0);
    }//GEN-LAST:event_jButton1ActionPerformed

    private void btnCerrarMenuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCerrarMenuActionPerformed
        // TODO add your handling code here:
        menu.setVisible(false);          // Solo se oculta el menú lateral
        btnAbrirMenu.setVisible(true);   // Se muestra el botón ☰
    }//GEN-LAST:event_btnCerrarMenuActionPerformed

    private void mnuIniciarSesionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuIniciarSesionActionPerformed
        jdIniciarSesion objIniciar = new jdIniciarSesion(this, true);
        objIniciar.setLocationRelativeTo(this);
        objIniciar.setVisible(true);
    }//GEN-LAST:event_mnuIniciarSesionActionPerformed

    private void mnuCerrarSesisonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuCerrarSesisonActionPerformed
        System.exit(0);
    }//GEN-LAST:event_mnuCerrarSesisonActionPerformed

    private void mnuMantTipoHabitacionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuMantTipoHabitacionActionPerformed
        jdManTipoHab obj = new jdManTipoHab(this, true);
        obj.setLocationRelativeTo(this);
        obj.setVisible(true);
    }//GEN-LAST:event_mnuMantTipoHabitacionActionPerformed

    private void mnuMantEmpleadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuMantEmpleadoActionPerformed

        jdManEmpleado objE = new jdManEmpleado(this, true);
        objE.setLocationRelativeTo(this);
        objE.setVisible(true);
    }//GEN-LAST:event_mnuMantEmpleadoActionPerformed

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        // TODO add your handling code here:
        /*   jdIniciarSesion objLogin = new jdIniciarSesion(this, true);
        objLogin.setLocationRelativeTo(this);
        objLogin.setVisible(true);*/
    }//GEN-LAST:event_formWindowOpened

    private void mnuMantHabitacionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuMantHabitacionActionPerformed
        jdMantHabitacion objHabitacion = new jdMantHabitacion(this, true);
        objHabitacion.setLocationRelativeTo(this);
        objHabitacion.setVisible(true);
    }//GEN-LAST:event_mnuMantHabitacionActionPerformed

    private void btnAbrirMenuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAbrirMenuActionPerformed
        // TODO add your handling code here:
        menu.setVisible(true);           // Se muestra el menú lateral
        btnAbrirMenu.setVisible(false);  // Se oculta el botón ☰
    }//GEN-LAST:event_btnAbrirMenuActionPerformed

    private void btnClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClienteActionPerformed
        jdManCliente objCliente = new jdManCliente(this, true);
        objCliente.setLocationRelativeTo(this);
        objCliente.setVisible(true);
    }//GEN-LAST:event_btnClienteActionPerformed

    private void mnuTipoEmpleadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuTipoEmpleadoActionPerformed
        // TODO add your handling code here:
        jdManTipoEmpleado objT = new jdManTipoEmpleado(this, true);
        objT.setLocationRelativeTo(this);
        objT.setVisible(true);
    }//GEN-LAST:event_mnuTipoEmpleadoActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAbrirMenu;
    private javax.swing.JButton btnCerrarMenu;
    private javax.swing.JButton btnCliente;
    private javax.swing.JButton btnEmpleado;
    private javax.swing.JButton btnHabitacion;
    private javax.swing.JButton btnReserva;
    private javax.swing.JButton btnServicio;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenu jMenu2;
    private javax.swing.JMenu jMenu3;
    private javax.swing.JMenu jMenu4;
    private javax.swing.JMenu jMenu5;
    private javax.swing.JMenu jMenu6;
    private javax.swing.JMenu jMenu7;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JMenuBar jMenuBar2;
    private javax.swing.JMenuItem jMenuItem1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JTextField lblFecha;
    private javax.swing.JTextField lblHora;
    private javax.swing.JPanel menu;
    private javax.swing.JMenuItem mnuCambiarContraseña;
    private javax.swing.JMenuItem mnuCambiarUsuario;
    private javax.swing.JMenuItem mnuCerrarSesison;
    private javax.swing.JMenuItem mnuIniciarSesion;
    private javax.swing.JMenuItem mnuMantCliente;
    private javax.swing.JMenuItem mnuMantEmpleado;
    private javax.swing.JMenuItem mnuMantHabitacion;
    private javax.swing.JMenuItem mnuMantTipoHabitacion;
    private javax.swing.JMenuItem mnuTipoEmpleado;
    private javax.swing.JPanel panelFechaHora;
    private javax.swing.JTextField txtUsuario;
    private javax.swing.JTextField txtUsuario1;
    // End of variables declaration//GEN-END:variables
}
