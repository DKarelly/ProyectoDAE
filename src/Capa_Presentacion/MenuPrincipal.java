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
//
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jMenuBar2 = new javax.swing.JMenuBar();
        jMenu5 = new javax.swing.JMenu();
        jMenu6 = new javax.swing.JMenu();
        panelPrincipal = new javax.swing.JPanel();
        lblPortada = new javax.swing.JLabel();
        panelFechaHora = new javax.swing.JPanel();
        lblFecha = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        lblHora = new javax.swing.JTextField();
        btnAbrirMenu = new javax.swing.JButton();
        menu = new javax.swing.JPanel();
        btnTipoHabitacion = new javax.swing.JButton();
        btnEmpleado = new javax.swing.JButton();
        btnTipoEmpleado = new javax.swing.JButton();
        btnCliente = new javax.swing.JButton();
        btnServicio = new javax.swing.JButton();
        btnHabitacion = new javax.swing.JButton();
        btnCerrarMenu = new javax.swing.JButton();
        panelUsuario = new javax.swing.JPanel();
        jLabel11 = new javax.swing.JLabel();
        lblUsuario = new javax.swing.JLabel();
        lblCargo = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jMenuBar1 = new javax.swing.JMenuBar();
        jMenu3 = new javax.swing.JMenu();
        mnuIniciarSesion = new javax.swing.JMenuItem();
        mnuCambiarUsuario = new javax.swing.JMenuItem();
        mnuCambiarContraseña = new javax.swing.JMenuItem();
        mnuCerrarSesison = new javax.swing.JMenuItem();
        jMenu4 = new javax.swing.JMenu();
        jMenu1 = new javax.swing.JMenu();
        mnuMantCliente = new javax.swing.JMenuItem();
        mnuMantEmpresa = new javax.swing.JMenuItem();
        mnuMantEmpleado = new javax.swing.JMenuItem();
        mnuMantHabitacion = new javax.swing.JMenuItem();
        mnuMantTipoHabitacion = new javax.swing.JMenuItem();
        mnuMantServicio = new javax.swing.JMenuItem();

        jMenu5.setText("File");
        jMenuBar2.add(jMenu5);

        jMenu6.setText("Edit");
        jMenuBar2.add(jMenu6);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("MENU PRINCIPAL HOTEL ROYAL MIRAGE");
        setMaximumSize(null);
        setMinimumSize(null);
        setPreferredSize(new java.awt.Dimension(800, 800));
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        panelPrincipal.setBackground(new java.awt.Color(255, 255, 255));
        panelPrincipal.setMinimumSize(new java.awt.Dimension(800, 800));

        lblPortada.setIcon(new javax.swing.ImageIcon(getClass().getResource("/RECURSOS/IMAGEN.png"))); // NOI18N

        panelFechaHora.setBackground(new java.awt.Color(255, 255, 255));
        panelFechaHora.setAlignmentX(0.0F);
        panelFechaHora.setAlignmentY(0.0F);

        lblFecha.setEditable(false);
        lblFecha.setBackground(new java.awt.Color(255, 255, 255));
        lblFecha.setFont(new java.awt.Font("Segoe UI Black", 1, 14)); // NOI18N

        jLabel4.setFont(new java.awt.Font("Segoe UI Black", 1, 14)); // NOI18N
        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/RECURSOS/fecha.png"))); // NOI18N
        jLabel4.setText("FECHA");

        jLabel5.setFont(new java.awt.Font("Segoe UI Black", 1, 14)); // NOI18N
        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/RECURSOS/hora.png"))); // NOI18N
        jLabel5.setText("HORA");

        lblHora.setEditable(false);
        lblHora.setBackground(new java.awt.Color(255, 255, 255));
        lblHora.setFont(new java.awt.Font("Segoe UI Black", 1, 14)); // NOI18N

        javax.swing.GroupLayout panelFechaHoraLayout = new javax.swing.GroupLayout(panelFechaHora);
        panelFechaHora.setLayout(panelFechaHoraLayout);
        panelFechaHoraLayout.setHorizontalGroup(
            panelFechaHoraLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelFechaHoraLayout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addComponent(jLabel4)
                .addGap(18, 18, 18)
                .addComponent(lblFecha, javax.swing.GroupLayout.PREFERRED_SIZE, 156, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(63, 63, 63)
                .addComponent(jLabel5)
                .addGap(18, 18, 18)
                .addComponent(lblHora, javax.swing.GroupLayout.PREFERRED_SIZE, 156, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(21, Short.MAX_VALUE))
        );
        panelFechaHoraLayout.setVerticalGroup(
            panelFechaHoraLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelFechaHoraLayout.createSequentialGroup()
                .addGap(6, 6, 6)
                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(panelFechaHoraLayout.createSequentialGroup()
                .addGap(13, 13, 13)
                .addComponent(lblFecha, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(panelFechaHoraLayout.createSequentialGroup()
                .addGap(8, 8, 8)
                .addComponent(jLabel5))
            .addGroup(panelFechaHoraLayout.createSequentialGroup()
                .addGap(13, 13, 13)
                .addComponent(lblHora, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        btnAbrirMenu.setBackground(new java.awt.Color(19, 43, 64));
        btnAbrirMenu.setForeground(new java.awt.Color(255, 255, 255));
        btnAbrirMenu.setText("☰");
        btnAbrirMenu.setMaximumSize(new java.awt.Dimension(19, 19));
        btnAbrirMenu.setMinimumSize(new java.awt.Dimension(19, 19));
        btnAbrirMenu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAbrirMenuActionPerformed(evt);
            }
        });

        menu.setBackground(new java.awt.Color(19, 43, 64));

        btnTipoHabitacion.setBackground(new java.awt.Color(217, 206, 193));
        btnTipoHabitacion.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        btnTipoHabitacion.setForeground(new java.awt.Color(255, 255, 255));
        btnTipoHabitacion.setIcon(new javax.swing.ImageIcon(getClass().getResource("/RECURSOS/tipo_hab.png"))); // NOI18N
        btnTipoHabitacion.setText("Tipo Habitación");
        btnTipoHabitacion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTipoHabitacionActionPerformed(evt);
            }
        });

        btnEmpleado.setBackground(new java.awt.Color(217, 206, 193));
        btnEmpleado.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        btnEmpleado.setForeground(new java.awt.Color(255, 255, 255));
        btnEmpleado.setIcon(new javax.swing.ImageIcon(getClass().getResource("/RECURSOS/tipo_emp.png"))); // NOI18N
        btnEmpleado.setText("Empleado");
        btnEmpleado.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEmpleadoActionPerformed(evt);
            }
        });

        btnTipoEmpleado.setBackground(new java.awt.Color(217, 206, 193));
        btnTipoEmpleado.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        btnTipoEmpleado.setForeground(new java.awt.Color(255, 255, 255));
        btnTipoEmpleado.setIcon(new javax.swing.ImageIcon(getClass().getResource("/RECURSOS/empleados.png"))); // NOI18N
        btnTipoEmpleado.setText("Tipo Empleado");
        btnTipoEmpleado.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTipoEmpleadoActionPerformed(evt);
            }
        });

        btnCliente.setBackground(new java.awt.Color(217, 206, 193));
        btnCliente.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        btnCliente.setForeground(new java.awt.Color(255, 255, 255));
        btnCliente.setIcon(new javax.swing.ImageIcon(getClass().getResource("/RECURSOS/client.png"))); // NOI18N
        btnCliente.setText("Cliente");
        btnCliente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnClienteActionPerformed(evt);
            }
        });

        btnServicio.setBackground(new java.awt.Color(217, 206, 193));
        btnServicio.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        btnServicio.setForeground(new java.awt.Color(255, 255, 255));
        btnServicio.setIcon(new javax.swing.ImageIcon(getClass().getResource("/RECURSOS/servicio.png"))); // NOI18N
        btnServicio.setText("Servicio");
        btnServicio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnServicioActionPerformed(evt);
            }
        });

        btnHabitacion.setBackground(new java.awt.Color(217, 206, 193));
        btnHabitacion.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        btnHabitacion.setForeground(new java.awt.Color(255, 255, 255));
        btnHabitacion.setIcon(new javax.swing.ImageIcon(getClass().getResource("/RECURSOS/hab.png"))); // NOI18N
        btnHabitacion.setText("Habitación");
        btnHabitacion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHabitacionActionPerformed(evt);
            }
        });

        btnCerrarMenu.setBackground(new java.awt.Color(255, 0, 0));
        btnCerrarMenu.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        btnCerrarMenu.setText("X");
        btnCerrarMenu.setBorder(null);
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
                        .addGap(169, 169, 169)
                        .addComponent(btnCerrarMenu, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(menuLayout.createSequentialGroup()
                        .addGap(29, 29, 29)
                        .addComponent(btnEmpleado, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(menuLayout.createSequentialGroup()
                        .addGap(29, 29, 29)
                        .addComponent(btnTipoEmpleado, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(menuLayout.createSequentialGroup()
                        .addGap(29, 29, 29)
                        .addComponent(btnCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(menuLayout.createSequentialGroup()
                        .addGap(29, 29, 29)
                        .addComponent(btnServicio, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(menuLayout.createSequentialGroup()
                        .addGap(29, 29, 29)
                        .addComponent(btnHabitacion, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(menuLayout.createSequentialGroup()
                        .addGap(29, 29, 29)
                        .addComponent(btnTipoHabitacion, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(22, Short.MAX_VALUE))
        );
        menuLayout.setVerticalGroup(
            menuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(menuLayout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addComponent(btnCerrarMenu)
                .addGap(21, 21, 21)
                .addComponent(btnEmpleado)
                .addGap(31, 31, 31)
                .addComponent(btnTipoEmpleado)
                .addGap(31, 31, 31)
                .addComponent(btnCliente)
                .addGap(31, 31, 31)
                .addComponent(btnServicio)
                .addGap(31, 31, 31)
                .addComponent(btnHabitacion)
                .addGap(31, 31, 31)
                .addComponent(btnTipoHabitacion)
                .addGap(24, 24, 24))
        );

        panelUsuario.setBackground(new java.awt.Color(19, 43, 64));
        panelUsuario.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel11.setIcon(new javax.swing.ImageIcon(getClass().getResource("/RECURSOS/empleadoICON.png"))); // NOI18N
        panelUsuario.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 30, -1, -1));

        lblUsuario.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        lblUsuario.setForeground(new java.awt.Color(255, 255, 255));
        lblUsuario.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        panelUsuario.add(lblUsuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 190, 160, 30));

        lblCargo.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        lblCargo.setForeground(new java.awt.Color(255, 255, 255));
        lblCargo.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        panelUsuario.add(lblCargo, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 240, 160, 30));

        jLabel7.setBackground(new java.awt.Color(255, 255, 255));
        jLabel7.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("Usuario:");
        panelUsuario.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 190, -1, -1));

        jLabel8.setBackground(new java.awt.Color(255, 255, 255));
        jLabel8.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("Cargo:");
        panelUsuario.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 240, -1, -1));

        javax.swing.GroupLayout panelPrincipalLayout = new javax.swing.GroupLayout(panelPrincipal);
        panelPrincipal.setLayout(panelPrincipalLayout);
        panelPrincipalLayout.setHorizontalGroup(
            panelPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblPortada, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(panelPrincipalLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(menu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnAbrirMenu, javax.swing.GroupLayout.PREFERRED_SIZE, 79, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(panelUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 286, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelPrincipalLayout.createSequentialGroup()
                .addContainerGap(378, Short.MAX_VALUE)
                .addComponent(panelFechaHora, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        panelPrincipalLayout.setVerticalGroup(
            panelPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelPrincipalLayout.createSequentialGroup()
                .addComponent(lblPortada)
                .addGroup(panelPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelPrincipalLayout.createSequentialGroup()
                        .addGap(53, 53, 53)
                        .addComponent(panelUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 285, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelPrincipalLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(menu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelPrincipalLayout.createSequentialGroup()
                        .addGap(39, 39, 39)
                        .addComponent(btnAbrirMenu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(panelFechaHora, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10))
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
        mnuCambiarContraseña.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuCambiarContraseñaActionPerformed(evt);
            }
        });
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

        jMenu1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/RECURSOS/clientemenu.png"))); // NOI18N
        jMenu1.setText("Cliente");

        mnuMantCliente.setFont(new java.awt.Font("Nirmala UI Semilight", 0, 14)); // NOI18N
        mnuMantCliente.setIcon(new javax.swing.ImageIcon(getClass().getResource("/RECURSOS/cliente.png"))); // NOI18N
        mnuMantCliente.setText("Persona");
        mnuMantCliente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuMantClienteActionPerformed(evt);
            }
        });
        jMenu1.add(mnuMantCliente);

        mnuMantEmpresa.setFont(new java.awt.Font("Nirmala UI Semilight", 0, 14)); // NOI18N
        mnuMantEmpresa.setIcon(new javax.swing.ImageIcon(getClass().getResource("/RECURSOS/empresa.png"))); // NOI18N
        mnuMantEmpresa.setText("Empresa");
        mnuMantEmpresa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuMantEmpresaActionPerformed(evt);
            }
        });
        jMenu1.add(mnuMantEmpresa);

        jMenu4.add(jMenu1);

        mnuMantEmpleado.setFont(new java.awt.Font("Nirmala UI Semilight", 0, 14)); // NOI18N
        mnuMantEmpleado.setIcon(new javax.swing.ImageIcon(getClass().getResource("/RECURSOS/empleado.png"))); // NOI18N
        mnuMantEmpleado.setText("Empleado");
        mnuMantEmpleado.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuMantEmpleadoActionPerformed(evt);
            }
        });
        jMenu4.add(mnuMantEmpleado);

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

        mnuMantServicio.setFont(new java.awt.Font("Nirmala UI Semilight", 0, 14)); // NOI18N
        mnuMantServicio.setIcon(new javax.swing.ImageIcon(getClass().getResource("/RECURSOS/servicio.png"))); // NOI18N
        mnuMantServicio.setText("Servicio");
        mnuMantServicio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuMantServicioActionPerformed(evt);
            }
        });
        jMenu4.add(mnuMantServicio);

        jMenuBar1.add(jMenu4);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelPrincipal, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelPrincipal, javax.swing.GroupLayout.PREFERRED_SIZE, 652, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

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
        jdManEmpleado obj = new jdManEmpleado(this, true);
        obj.setLocationRelativeTo(this);
        obj.setVisible(true);
    }//GEN-LAST:event_mnuMantEmpleadoActionPerformed

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
      /*  // TODO add your handling code here:
        jdIniciarSesion objLogin = new jdIniciarSesion(this, true);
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

    private void mnuMantServicioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuMantServicioActionPerformed
        // TODO add your handling code here:
        jdManServicio obj = new jdManServicio(this, true);
        obj.setLocationRelativeTo(this);
        obj.setVisible(true);
    }//GEN-LAST:event_mnuMantServicioActionPerformed

    private void mnuMantClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuMantClienteActionPerformed
        // TODO add your handling code here:
        jdManCliente obj = new jdManCliente(this, true);
        obj.setLocationRelativeTo(this);
        obj.setVisible(true);
    }//GEN-LAST:event_mnuMantClienteActionPerformed

    private void btnEmpleadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEmpleadoActionPerformed
        // TODO add your handling code here:
        jdManTipoHab obj = new jdManTipoHab(this, true);
        obj.setLocationRelativeTo(this);
        obj.setVisible(true);
    }//GEN-LAST:event_btnEmpleadoActionPerformed

    private void btnTipoEmpleadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTipoEmpleadoActionPerformed
        // TODO add your handling code here:
        jdManTipoEmpleado obj = new jdManTipoEmpleado(this, true);
        obj.setLocationRelativeTo(this);
        obj.setVisible(true);
    }//GEN-LAST:event_btnTipoEmpleadoActionPerformed

    private void btnClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClienteActionPerformed
        // TODO add your handling code here:
        jdManCliente obj = new jdManCliente(this, true);
        obj.setLocationRelativeTo(this);
        obj.setVisible(true);
    }//GEN-LAST:event_btnClienteActionPerformed

    private void btnServicioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnServicioActionPerformed
        // TODO add your handling code here:
        jdManServicio obj = new jdManServicio(this, true);
        obj.setLocationRelativeTo(this);
        obj.setVisible(true);
    }//GEN-LAST:event_btnServicioActionPerformed

    private void btnHabitacionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHabitacionActionPerformed
        // TODO add your handling code here:
        jdMantHabitacion obj = new jdMantHabitacion(this, true);
        obj.setLocationRelativeTo(this);
        obj.setVisible(true);
    }//GEN-LAST:event_btnHabitacionActionPerformed

    private void btnTipoHabitacionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTipoHabitacionActionPerformed
        // TODO add your handling code here:
        jdManTipoHab obj = new jdManTipoHab(this, true);
        obj.setLocationRelativeTo(this);
        obj.setVisible(true);
    }//GEN-LAST:event_btnTipoHabitacionActionPerformed

    private void mnuMantEmpresaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuMantEmpresaActionPerformed
        // TODO add your handling code here:
        jdEmpresa objEmpresa = new jdEmpresa(this, true);
        objEmpresa.setVisible(true);
        objEmpresa.setLocationRelativeTo(this);
    }//GEN-LAST:event_mnuMantEmpresaActionPerformed

    private void mnuCambiarContraseñaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuCambiarContraseñaActionPerformed
        // TODO add your handling code here:
        String usuario = lblUsuario.getText().trim();
        jdCambiarContra objCambiarContra = new jdCambiarContra(null, true, usuario);
            objCambiarContra.lblUsuario.setText(usuario);
            objCambiarContra.setLocationRelativeTo(this);
            objCambiarContra.setVisible(true);
    }//GEN-LAST:event_mnuCambiarContraseñaActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAbrirMenu;
    private javax.swing.JButton btnCerrarMenu;
    private javax.swing.JButton btnCliente;
    private javax.swing.JButton btnEmpleado;
    private javax.swing.JButton btnHabitacion;
    private javax.swing.JButton btnServicio;
    private javax.swing.JButton btnTipoEmpleado;
    private javax.swing.JButton btnTipoHabitacion;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenu jMenu3;
    private javax.swing.JMenu jMenu4;
    private javax.swing.JMenu jMenu5;
    private javax.swing.JMenu jMenu6;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JMenuBar jMenuBar2;
    public static javax.swing.JLabel lblCargo;
    private javax.swing.JTextField lblFecha;
    private javax.swing.JTextField lblHora;
    private javax.swing.JLabel lblPortada;
    public static javax.swing.JLabel lblUsuario;
    private javax.swing.JPanel menu;
    private javax.swing.JMenuItem mnuCambiarContraseña;
    private javax.swing.JMenuItem mnuCambiarUsuario;
    private javax.swing.JMenuItem mnuCerrarSesison;
    private javax.swing.JMenuItem mnuIniciarSesion;
    private javax.swing.JMenuItem mnuMantCliente;
    private javax.swing.JMenuItem mnuMantEmpleado;
    private javax.swing.JMenuItem mnuMantEmpresa;
    private javax.swing.JMenuItem mnuMantHabitacion;
    private javax.swing.JMenuItem mnuMantServicio;
    private javax.swing.JMenuItem mnuMantTipoHabitacion;
    private javax.swing.JPanel panelFechaHora;
    private javax.swing.JPanel panelPrincipal;
    private javax.swing.JPanel panelUsuario;
    // End of variables declaration//GEN-END:variables
}
