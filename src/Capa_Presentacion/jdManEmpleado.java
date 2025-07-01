package Capa_Presentacion;

import Capa_Negocio.clsEmpleado;
import Capa_Negocio.clsTipoEmpleado;
import java.awt.BorderLayout;
import java.awt.Graphics;
import java.awt.Image;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Vector;
import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author LOQ
 */
public class jdManEmpleado extends javax.swing.JDialog {

    clsEmpleado objEmp = new clsEmpleado();
    clsTipoEmpleado objTipo = new clsTipoEmpleado();

    /**
     * Creates new form jdManEmpleado
     */
    public jdManEmpleado(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        listarEmpleados();
        listarTipoEmpleados();
        txtCodigo.requestFocus();
        FondoPanel fondo = new FondoPanel();  // Crear el fondo
        pnlFondo.setLayout(new BorderLayout());  // Mantén el layout que necesites
        pnlFondo.add(fondo, BorderLayout.CENTER);  // Agregar el panel de fondo dentro del panel diseñado
        pnlFondo.revalidate();  // Refresca el panel
        pnlFondo.repaint();     // Fuerza la actualización del fondo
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

    private void listarEmpleados() {
        ResultSet rsEmpleados = null;
        Vector registro;
        String estado = "";
        String sexo = "";
        String fechaBaja = "";
        DefaultTableModel modelo = new DefaultTableModel();

        modelo.addColumn("ID");
        modelo.addColumn("DNI");
        modelo.addColumn("Nombre Completo");
        modelo.addColumn("Sexo");
        modelo.addColumn("Dirección");
        modelo.addColumn("Telefono");
        modelo.addColumn("Correo");
        modelo.addColumn("Cargo");
        modelo.addColumn("Fecha Registro");
        modelo.addColumn("Fecha Baja");
        modelo.addColumn("Usuario");
        modelo.addColumn("Estado");

        try {
//              idempleado, tipoEmpleado, nombreCompleto, dniempleado, usuarioempleado, contraseña, 
//              estadoempleado, sexoempleado, telefono, direccion, correo,
//              fecharegistroempleado, fechabajaempleado

            rsEmpleados = objEmp.listarEmpleados();
            while (rsEmpleados.next()) {
                if (rsEmpleados.getString("estadoEmpleado").equals("t")) {
                    estado = "Activo";
                } else {
                    estado = "Inactivo";
                }

                if (rsEmpleados.getString("sexoEmpleado").equals("F")) {
                    sexo = "Femenino";
                } else {
                    sexo = "Masculino";
                }

                registro = new Vector();
                registro.add(0, rsEmpleados.getString("idEmpleado"));
                registro.add(1, rsEmpleados.getString("dniEmpleado"));
                registro.add(2, rsEmpleados.getString("nombreCompleto"));
                registro.add(3, sexo);
                registro.add(4, rsEmpleados.getString("direccion"));
                registro.add(5, rsEmpleados.getString("telefono"));
                registro.add(6, rsEmpleados.getString("correo"));
                registro.add(7, rsEmpleados.getString("tipoEmpleado"));
                registro.add(8, rsEmpleados.getString("fechaRegistroEmpleado"));
                registro.add(9, fechaBaja);
                registro.add(10, rsEmpleados.getString("usuarioEmpleado"));
                registro.add(11, estado);
                modelo.addRow(registro);
            }
            tblEmpleados.setModel(modelo);

            // Ajustar anchos de columnas
            tblEmpleados.getColumnModel().getColumn(0).setPreferredWidth(40);   // ID
            tblEmpleados.getColumnModel().getColumn(1).setPreferredWidth(80);   // DNI
            tblEmpleados.getColumnModel().getColumn(2).setPreferredWidth(240);  // Nombre Completo
            tblEmpleados.getColumnModel().getColumn(3).setPreferredWidth(90);   // Sexo
            tblEmpleados.getColumnModel().getColumn(4).setPreferredWidth(140);  // Dirección
            tblEmpleados.getColumnModel().getColumn(5).setPreferredWidth(100);  // Teléfono
            tblEmpleados.getColumnModel().getColumn(6).setPreferredWidth(150);  // Correo
            tblEmpleados.getColumnModel().getColumn(7).setPreferredWidth(120);  // Cargo
            tblEmpleados.getColumnModel().getColumn(8).setPreferredWidth(100);  // Fecha Registro
            tblEmpleados.getColumnModel().getColumn(9).setPreferredWidth(100); // Fecha Baja
            tblEmpleados.getColumnModel().getColumn(10).setPreferredWidth(70);  // Usuario
            tblEmpleados.getColumnModel().getColumn(11).setPreferredWidth(60);  // Estado

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void limpiarControles() {
        txtCodigo.setText("");
        txtApeMaterno.setText("");
        txtApePaterno.setText("");
        txtCorreo.setText("");
        txtDireccion.setText("");
        txtNombres.setText("");
        txtTelefono.setText("");
        txtUser.setText("");
        cbxSexo.setSelectedIndex(0);
        cbxTipoEmpleado.setSelectedIndex(0);
        jDateFechaReg.setDate(null);
        jDateFechaBaja.setDate(null);
        chkEstado.setSelected(false);
        pswContra1.setText("");
        pswContra2.setText("");
        txtDni.setText("");
    }

    private void listarTipoEmpleados() {
        ResultSet rsEmp = null;
        DefaultComboBoxModel modeloEmpl = new DefaultComboBoxModel();

        cbxTipoEmpleado.setModel(modeloEmpl);

        try {
            rsEmp = objTipo.listarTipoEmpleados();
            while (rsEmp.next()) {
                modeloEmpl.addElement(rsEmp.getString("rol"));
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al listar los empleados --> " + e.getMessage());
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

        pnlFondo = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        txtCodigo = new javax.swing.JTextField();
        txtNombres = new javax.swing.JTextField();
        txtApePaterno = new javax.swing.JTextField();
        txtApeMaterno = new javax.swing.JTextField();
        jSeparator4 = new javax.swing.JSeparator();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        txtDireccion = new javax.swing.JTextField();
        jDateFechaReg = new com.toedter.calendar.JDateChooser();
        jDateFechaBaja = new com.toedter.calendar.JDateChooser();
        jLabel14 = new javax.swing.JLabel();
        txtTelefono = new javax.swing.JTextField();
        jLabel16 = new javax.swing.JLabel();
        txtCorreo = new javax.swing.JTextField();
        jLabel17 = new javax.swing.JLabel();
        txtUser = new javax.swing.JTextField();
        pswContra1 = new javax.swing.JPasswordField();
        pswContra2 = new javax.swing.JPasswordField();
        btnBuscar = new javax.swing.JButton();
        jLabel18 = new javax.swing.JLabel();
        txtDni = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        cbxSexo = new javax.swing.JComboBox<>();
        jLabel15 = new javax.swing.JLabel();
        chkEstado = new javax.swing.JCheckBox();
        cbxTipoEmpleado = new javax.swing.JComboBox<>();
        jPanel4 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblEmpleados = new javax.swing.JTable();
        jPanel3 = new javax.swing.JPanel();
        btnNuevo = new javax.swing.JButton();
        btnModificar = new javax.swing.JButton();
        btnDarBaja = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        btnSalir = new javax.swing.JButton();
        jLabel19 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        pnlFondo.setBackground(new java.awt.Color(19, 43, 64));

        jPanel2.setBackground(new java.awt.Color(241, 245, 247));

        jLabel2.setBackground(new java.awt.Color(61, 76, 84));
        jLabel2.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(61, 76, 84));
        jLabel2.setText("Código:");

        jLabel3.setBackground(new java.awt.Color(61, 76, 84));
        jLabel3.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(61, 76, 84));
        jLabel3.setText("Nombres:");

        jLabel4.setBackground(new java.awt.Color(61, 76, 84));
        jLabel4.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(61, 76, 84));
        jLabel4.setText("Apellido Paterno:");

        jLabel5.setBackground(new java.awt.Color(61, 76, 84));
        jLabel5.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(61, 76, 84));
        jLabel5.setText("Apellido Materno:");

        jSeparator4.setBackground(new java.awt.Color(29, 55, 89));
        jSeparator4.setForeground(new java.awt.Color(61, 76, 84));
        jSeparator4.setOrientation(javax.swing.SwingConstants.VERTICAL);

        jLabel8.setBackground(new java.awt.Color(61, 76, 84));
        jLabel8.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(61, 76, 84));
        jLabel8.setText("Dirección:");

        jLabel9.setBackground(new java.awt.Color(61, 76, 84));
        jLabel9.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(61, 76, 84));
        jLabel9.setText("Teléfono:");

        jLabel10.setBackground(new java.awt.Color(61, 76, 84));
        jLabel10.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(61, 76, 84));
        jLabel10.setText("Tipo Empleado:");

        jLabel11.setBackground(new java.awt.Color(61, 76, 84));
        jLabel11.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(61, 76, 84));
        jLabel11.setText("Fecha Registro:");

        jLabel12.setBackground(new java.awt.Color(61, 76, 84));
        jLabel12.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(61, 76, 84));
        jLabel12.setText("Fecha de Baja:");

        jLabel13.setBackground(new java.awt.Color(61, 76, 84));
        jLabel13.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(61, 76, 84));
        jLabel13.setText("Usuario:");

        jLabel14.setBackground(new java.awt.Color(61, 76, 84));
        jLabel14.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(61, 76, 84));
        jLabel14.setText("Contraseña:");

        jLabel16.setBackground(new java.awt.Color(61, 76, 84));
        jLabel16.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(61, 76, 84));
        jLabel16.setText("Correo:");

        jLabel17.setBackground(new java.awt.Color(61, 76, 84));
        jLabel17.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        jLabel17.setForeground(new java.awt.Color(61, 76, 84));
        jLabel17.setText("Confirmar contraseña:");

        btnBuscar.setBackground(new java.awt.Color(161, 193, 210));
        btnBuscar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/RECURSOS/buscarrrr.png"))); // NOI18N
        btnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarActionPerformed(evt);
            }
        });

        jLabel18.setBackground(new java.awt.Color(61, 76, 84));
        jLabel18.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        jLabel18.setForeground(new java.awt.Color(61, 76, 84));
        jLabel18.setText("DNI:");

        jLabel6.setBackground(new java.awt.Color(61, 76, 84));
        jLabel6.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(61, 76, 84));
        jLabel6.setText("Sexo:");

        cbxSexo.setFont(new java.awt.Font("Century Gothic", 0, 14)); // NOI18N
        cbxSexo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Masculino", "Femenino" }));

        jLabel15.setBackground(new java.awt.Color(255, 255, 255));
        jLabel15.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(61, 76, 84));
        jLabel15.setText("Estado:");

        chkEstado.setFont(new java.awt.Font("Century Gothic", 0, 14)); // NOI18N
        chkEstado.setText("Activo");

        cbxTipoEmpleado.setFont(new java.awt.Font("Century Gothic", 0, 14)); // NOI18N
        cbxTipoEmpleado.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel15, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(20, 20, 20)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addComponent(txtApeMaterno, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createSequentialGroup()
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(chkEstado, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(cbxSexo, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(0, 0, Short.MAX_VALUE))))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(jLabel3, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel18, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel4, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 122, Short.MAX_VALUE))
                            .addComponent(jLabel10))
                        .addGap(20, 20, 20)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtApePaterno, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(txtNombres, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(txtDni, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(cbxTipoEmpleado, 0, 200, Short.MAX_VALUE)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(txtCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(btnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addGap(20, 20, 20)
                .addComponent(jSeparator4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel14, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel17, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel16, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtCorreo)
                            .addComponent(jDateFechaReg, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jDateFechaBaja, javax.swing.GroupLayout.DEFAULT_SIZE, 250, Short.MAX_VALUE)
                            .addComponent(pswContra2)
                            .addComponent(pswContra1)
                            .addComponent(txtUser)))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(20, 20, 20))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGap(18, 18, 18)))
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtTelefono, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtDireccion, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(20, 20, 20))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jSeparator4)
                .addContainerGap())
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(txtCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(btnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(20, 20, 20)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel10)
                            .addComponent(cbxTipoEmpleado, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(20, 20, 20)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtDni, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel18, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(20, 20, 20)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtNombres, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(20, 20, 20)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtApePaterno)
                            .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(20, 20, 20)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtApeMaterno, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(20, 20, 20)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE, false)
                            .addComponent(cbxSexo)
                            .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(20, 20, 20)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel15, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(chkEstado, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtTelefono, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(20, 20, 20)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtDireccion, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(20, 20, 20)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel16, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtCorreo, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(20, 20, 20)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jDateFechaReg, javax.swing.GroupLayout.DEFAULT_SIZE, 30, Short.MAX_VALUE)
                            .addComponent(jLabel11, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(20, 20, 20)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jDateFechaBaja, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(20, 20, 20)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtUser, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(20, 20, 20)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel14, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(pswContra1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(20, 20, 20)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(pswContra2, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel17, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(20, 20, 20))
        );

        jPanel4.setBackground(new java.awt.Color(241, 245, 247));

        tblEmpleados.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblEmpleadosMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblEmpleados);

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 1023, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 191, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20))
        );

        jPanel3.setBackground(new java.awt.Color(241, 245, 247));

        btnNuevo.setBackground(new java.awt.Color(161, 193, 210));
        btnNuevo.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        btnNuevo.setForeground(new java.awt.Color(255, 255, 255));
        btnNuevo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/RECURSOS/add.png"))); // NOI18N
        btnNuevo.setText("Nuevo");
        btnNuevo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNuevoActionPerformed(evt);
            }
        });

        btnModificar.setBackground(new java.awt.Color(161, 193, 210));
        btnModificar.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        btnModificar.setForeground(new java.awt.Color(255, 255, 255));
        btnModificar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/RECURSOS/modificar.png"))); // NOI18N
        btnModificar.setText("Modificar");
        btnModificar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModificarActionPerformed(evt);
            }
        });

        btnDarBaja.setBackground(new java.awt.Color(161, 193, 210));
        btnDarBaja.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        btnDarBaja.setForeground(new java.awt.Color(255, 255, 255));
        btnDarBaja.setIcon(new javax.swing.ImageIcon(getClass().getResource("/RECURSOS/darBaja.png"))); // NOI18N
        btnDarBaja.setText("Dar de baja");
        btnDarBaja.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDarBajaActionPerformed(evt);
            }
        });

        btnLimpiar.setBackground(new java.awt.Color(161, 193, 210));
        btnLimpiar.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        btnLimpiar.setForeground(new java.awt.Color(255, 255, 255));
        btnLimpiar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/RECURSOS/limpiar.png"))); // NOI18N
        btnLimpiar.setText("Limpiar");
        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarActionPerformed(evt);
            }
        });

        btnSalir.setBackground(new java.awt.Color(161, 193, 210));
        btnSalir.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        btnSalir.setForeground(new java.awt.Color(255, 255, 255));
        btnSalir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/RECURSOS/close.png"))); // NOI18N
        btnSalir.setText("Salir");
        btnSalir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSalirActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(btnLimpiar, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnModificar, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnNuevo, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnDarBaja, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnSalir, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(20, 20, 20))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(btnNuevo, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addComponent(btnModificar, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addComponent(btnDarBaja, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addComponent(btnLimpiar, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addComponent(btnSalir, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30))
        );

        jLabel19.setFont(new java.awt.Font("Berlin Sans FB Demi", 1, 36)); // NOI18N
        jLabel19.setForeground(new java.awt.Color(255, 255, 255));
        jLabel19.setText("Mantenimiento - Empleado");

        javax.swing.GroupLayout pnlFondoLayout = new javax.swing.GroupLayout(pnlFondo);
        pnlFondo.setLayout(pnlFondoLayout);
        pnlFondoLayout.setHorizontalGroup(
            pnlFondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlFondoLayout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(pnlFondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(pnlFondoLayout.createSequentialGroup()
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(20, 20, 20)
                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel19, javax.swing.GroupLayout.PREFERRED_SIZE, 499, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(20, 20, 20))
        );
        pnlFondoLayout.setVerticalGroup(
            pnlFondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlFondoLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addComponent(jLabel19, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addGroup(pnlFondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(20, 20, 20)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlFondo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlFondo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnSalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalirActionPerformed
        // TODO add your handling code here:
        this.dispose();
    }//GEN-LAST:event_btnSalirActionPerformed

    private void btnNuevoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNuevoActionPerformed
        // TODO add your handling code here:
        txtUser.setEnabled(true);
        try {
            if (btnNuevo.getText().equals("Nuevo")) {
                btnNuevo.setText("Guardar");
                txtCodigo.setText(objEmp.generarCodigoEmpleado().toString());
                txtCodigo.requestFocus();
                limpiarControles();
            } else {
                // 1. Validación de campos vacíos
                if (txtCodigo.getText().isEmpty() || txtNombres.getText().isEmpty() || txtApePaterno.getText().isEmpty() || txtDni.getText().isEmpty()
                        || txtApeMaterno.getText().isEmpty() || txtTelefono.getText().isEmpty() || txtDireccion.getText().isEmpty()
                        || txtCorreo.getText().isEmpty() || txtUser.getText().isEmpty()
                        || pswContra1.getPassword().length == 0 || pswContra2.getPassword().length == 0
                        || jDateFechaReg.getCalendar() == null) {

                    JOptionPane.showMessageDialog(this, "Por favor, completa todos los campos obligatorios.");
                    txtCodigo.requestFocus();
                    return;
                }

                // Fechas actuales
                Date hoy = new Date();
                Date fechaReg = jDateFechaReg.getCalendar().getTime();
                Date fechaBaja = null;
                if (jDateFechaBaja.getCalendar() != null) {
                    fechaBaja = jDateFechaBaja.getCalendar().getTime();
                }

                // 2. Validación de formato del DNI (exactamente 8 dígitos numéricos)
                if (!txtDni.getText().matches("\\d{8}")) {
                    JOptionPane.showMessageDialog(this, "El DNI debe tener exactamente 8 dígitos numéricos.");
                    txtDni.setText("");
                    return;
                }

                // Validar que el DNI no esté duplicado (en otro empleado)
                if (objEmp.dniExisteEnOtroEmpleado(txtDni.getText(), Integer.parseInt(txtCodigo.getText()))) {
                    JOptionPane.showMessageDialog(this, "El DNI ingresado ya está registrado para otro empleado.");
                    txtDni.setText("");
                    return;
                }

                // 3. Validación de teléfono (solo números y entre 7 y 15 dígitos)
                if (!txtTelefono.getText().matches("\\d{7,15}")) {
                    JOptionPane.showMessageDialog(this, "El teléfono debe contener solo números (mínimo 7, máximo 15 dígitos).");
                    txtTelefono.setText("");
                    return;
                }

                // 4. Validar correo electrónico con expresión regular simple
                if (!txtCorreo.getText().matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) {
                    JOptionPane.showMessageDialog(this, "El correo electrónico no tiene un formato válido.");
                    txtCorreo.setText("");
                    return;
                }

                if (fechaReg.after(hoy)) {
                    JOptionPane.showMessageDialog(this, "La fecha de registro no puede ser mayor a la fecha actual.");
                    jDateFechaReg.setDate(null);
                    return;
                }
                if (fechaBaja != null && fechaBaja.after(hoy)) {
                    JOptionPane.showMessageDialog(this, "La fecha de baja no puede ser mayor a la fecha actual.");
                    jDateFechaBaja.setDate(null);
                    return;
                }

                // 7. Validar que fechaRegistro < fechaBaja (si hay fechaBaja)
                if (fechaBaja != null && !fechaReg.before(fechaBaja)) {
                    JOptionPane.showMessageDialog(this, "La fecha de registro debe ser menor a la fecha de baja.");
                    return;
                }

                String contra1 = new String(pswContra1.getPassword());
                String contra2 = new String(pswContra2.getPassword());

                // 8. Validar longitud mínima de contraseña
                if (contra1.length() < 8) {
                    JOptionPane.showMessageDialog(this, "La contraseña debe tener al menos 8 caracteres.");
                    pswContra1.setText("");
                    return;
                }

                // 9. Validar contraseñas iguales
                if (!contra1.equals(contra2)) {
                    JOptionPane.showMessageDialog(this, "Las contraseñas no coinciden.");
                    pswContra2.setText("");
                    return;
                }

                // 10. Validar coherencia entre estado y fechaBaja
                boolean estadoActivo = chkEstado.isSelected();
                if (fechaBaja == null && !estadoActivo) {
                    JOptionPane.showMessageDialog(this, "Si no hay fecha de baja, el estado debe estar activo.");
                    chkEstado.setSelected(true);
                    return;
                }
                if (fechaBaja != null && estadoActivo) {
                    JOptionPane.showMessageDialog(this, "Si hay fecha de baja, el estado debe estar inactivo.");
                    chkEstado.setSelected(false);
                    return;
                }

                // 11. Validar que usuario no exista ya
                if (objEmp.existeUser(txtUser.getText())) {
                    JOptionPane.showMessageDialog(this, "El nombre de usuario ya existe. Elige otro.");
                    return;
                }

                // Si todo está validado correctamente, registrar
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                String fecReg = sdf.format(fechaReg);
                String fecBaj = (fechaBaja != null) ? sdf.format(fechaBaja) : null;

                char sexo;
                if (cbxSexo.getSelectedItem().toString().equals("Femenino")) {
                    sexo = 'F';
                } else {
                    sexo = 'M';
                }

                btnNuevo.setText("Nuevo");
                objEmp.registrarEmpleado(
                        Integer.parseInt(txtCodigo.getText()), // idEmpleado
                        objTipo.obtenerCodigoTipo(cbxTipoEmpleado.getSelectedItem().toString()),
                        txtNombres.getText(),
                        txtApePaterno.getText(),
                        txtApeMaterno.getText(),
                        txtDni.getText(), // dniEmpleado
                        txtUser.getText(),
                        contra2,
                        estadoActivo,
                        sexo,
                        txtTelefono.getText(),
                        txtDireccion.getText(),
                        txtCorreo.getText(),
                        fecReg,
                        fecBaj
                );

                limpiarControles();
                listarEmpleados();
                JOptionPane.showMessageDialog(this, "Registro exitoso");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }//GEN-LAST:event_btnNuevoActionPerformed

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        // TODO add your handling code here:
        ResultSet rsEmpleado = null;
        try {
            if (txtCodigo.getText().equals("")) {
                JOptionPane.showMessageDialog(this, "Debe ingresar un código para buscar");
            } else {
                rsEmpleado = objEmp.buscarEmpleado(Integer.parseInt(txtCodigo.getText()));
                if (rsEmpleado.next()) {
                    txtDni.setText(rsEmpleado.getString("dniEmpleado"));
                    txtNombres.setText(rsEmpleado.getString("nombreEmpleado"));
                    txtApePaterno.setText(rsEmpleado.getString("apePaternoEmpleado"));
                    txtApeMaterno.setText(rsEmpleado.getString("apeMaternoEmpleado"));
                    chkEstado.setSelected(rsEmpleado.getBoolean("estadoEmpleado"));
                    pswContra1.setText(rsEmpleado.getString("contraseña"));
                    String sexo = rsEmpleado.getString("sexoEmpleado");
                    if (sexo.equals("F")) {
                        cbxSexo.setSelectedItem("Femenino");
                    } else {
                        cbxSexo.setSelectedItem("Masculino");
                    }
                    txtTelefono.setText(rsEmpleado.getString("telefono"));
                    jDateFechaReg.setDate(rsEmpleado.getDate("fechaRegistroEmpleado"));
                    Date fechaBaja = rsEmpleado.getDate("fechaBajaEmpleado");
                    if (fechaBaja != null) {
                        jDateFechaBaja.setDate(fechaBaja);
                    } else {
                        jDateFechaBaja.setDate(null);
                    }

                    int rol = rsEmpleado.getInt("idtipoEmpleado");
                    if (rol == 1) {
                        cbxTipoEmpleado.setSelectedIndex(0);
                    } else if (rol == 2) {
                        cbxTipoEmpleado.setSelectedIndex(1);
                    } else if (rol == 3) {
                        cbxTipoEmpleado.setSelectedIndex(2);
                    }

                    txtDireccion.setText(rsEmpleado.getString("direccion"));
                    txtCorreo.setText(rsEmpleado.getString("correo"));
                    txtUser.setText(rsEmpleado.getString("usuarioEmpleado"));

                    rsEmpleado.close();
                } else {
                    JOptionPane.showMessageDialog(this, "Código de empleado no existe");
                    limpiarControles();
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void tblEmpleadosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblEmpleadosMouseClicked
        // TODO add your handling code here:
        txtCodigo.setText(String.valueOf(tblEmpleados.getValueAt(tblEmpleados.getSelectedRow(), 0)));
        btnBuscarActionPerformed(null);
        txtUser.setEnabled(false);
    }//GEN-LAST:event_tblEmpleadosMouseClicked

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        // TODO add your handling code here:
        limpiarControles();
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnDarBajaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDarBajaActionPerformed
        // TODO add your handling code here:
        try {
            if (txtCodigo.getText().equals("")) {
                JOptionPane.showMessageDialog(this, "Debe ingresar un código para dar de baja!");
            } else {
                int confirmar = JOptionPane.showOptionDialog(
                        null,
                        "¿Está seguro de dar de baja al empleado: " + txtNombres.getText() + "?",
                        "Pregunta",
                        JOptionPane.YES_NO_CANCEL_OPTION,
                        JOptionPane.QUESTION_MESSAGE,
                        null,
                        new Object[]{"SI", "NO"},
                        "SI"
                );

                if (confirmar == JOptionPane.YES_OPTION) {
                    int rp = objEmp.darBaja(Integer.parseInt(txtCodigo.getText()));
                    if (rp == 1) {
                        JOptionPane.showMessageDialog(this, "Empleado dado de baja correctamente");
                        limpiarControles();
                        listarEmpleados();
                    } else {
                        JOptionPane.showMessageDialog(this, "Código a dar de baja no existe");
                        limpiarControles();

                    }

                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }//GEN-LAST:event_btnDarBajaActionPerformed

    private void btnModificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificarActionPerformed
        // TODO add your handling code here:
        try {
            if (txtCodigo.getText().equals("")) {
                JOptionPane.showMessageDialog(this, "Debe ingresar un código para modificar!");
                return;
            }

            // Validación de campos vacíos
            if (txtNombres.getText().isEmpty() || txtApePaterno.getText().isEmpty() || txtDni.getText().isEmpty()
                    || txtApeMaterno.getText().isEmpty() || txtTelefono.getText().isEmpty() || txtDireccion.getText().isEmpty()
                    || txtCorreo.getText().isEmpty() || txtUser.getText().isEmpty()
                    || pswContra1.getPassword().length == 0 || pswContra2.getPassword().length == 0
                    || jDateFechaReg.getCalendar() == null) {

                JOptionPane.showMessageDialog(this, "Por favor, completa todos los campos obligatorios.");
                return;
            }

            Date hoy = new Date();
            Date fechaReg = jDateFechaReg.getCalendar().getTime();
            Date fechaBaja = null;
            if (jDateFechaBaja.getCalendar() != null) {
                fechaBaja = jDateFechaBaja.getCalendar().getTime();
            }

            // Validar DNI
            if (!txtDni.getText().matches("\\d{8}")) {
                JOptionPane.showMessageDialog(this, "El DNI debe tener exactamente 8 dígitos numéricos.");
                txtDni.setText("");
                return;
            }

            // Validar que el DNI no esté duplicado (en otro empleado)
            if (objEmp.dniExisteEnOtroEmpleado(txtDni.getText(), Integer.parseInt(txtCodigo.getText()))) {
                JOptionPane.showMessageDialog(this, "El DNI ingresado ya está registrado para otro empleado.");
                txtDni.setText("");
                return;
            }

            // Validar teléfono
            if (!txtTelefono.getText().matches("\\d{7,15}")) {
                JOptionPane.showMessageDialog(this, "El teléfono debe contener solo números (mínimo 7, máximo 15 dígitos).");
                txtTelefono.setText("");
                return;
            }

            // Validar correo
            if (!txtCorreo.getText().matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) {
                JOptionPane.showMessageDialog(this, "El correo electrónico no tiene un formato válido.");
                txtCorreo.setText("");
                return;
            }

            if (fechaReg.after(hoy)) {
                JOptionPane.showMessageDialog(this, "La fecha de registro no puede ser mayor a hoy.");
                jDateFechaReg.setDate(null);
                return;
            }
            if (fechaBaja != null && fechaBaja.after(hoy)) {
                JOptionPane.showMessageDialog(this, "La fecha de baja no puede ser mayor a hoy.");
                jDateFechaBaja.setDate(null);
                return;
            }

            // Validar contraseñas
            String contra1 = new String(pswContra1.getPassword());
            String contra2 = new String(pswContra2.getPassword());

            if (contra1.length() < 8) {
                JOptionPane.showMessageDialog(this, "La contraseña debe tener al menos 8 caracteres.");
                pswContra1.setText("");
                return;
            }

            if (!contra1.equals(contra2)) {
                JOptionPane.showMessageDialog(this, "Las contraseñas no coinciden.");
                pswContra2.setText("");
                return;
            }

            /// Validar que fechaReg < fechaBaja
            boolean estadoActivo = chkEstado.isSelected();
            if (fechaBaja != null && !fechaReg.before(fechaBaja)) {
                JOptionPane.showMessageDialog(this, "La fecha de registro debe ser menor a la fecha de baja.");
                return;
            }

            // Validar estado activo
            if (estadoActivo) {
                fechaBaja = null;
            } else {
                fechaBaja = hoy;
            }

            int confirmar = JOptionPane.showOptionDialog(
                    null,
                    "¿Está seguro de modificar al empleado: " + txtNombres.getText() + "?",
                    "Confirmar modificación",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    new Object[]{"SI", "NO"},
                    "SI"
            );

            if (confirmar == JOptionPane.YES_OPTION) {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                String fecReg = sdf.format(fechaReg);
                String fecBaj = (fechaBaja != null) ? sdf.format(fechaBaja) : null;

                char sexo = cbxSexo.getSelectedItem().toString().equals("Femenino") ? 'F' : 'M';

                int rp = objEmp.modificarEmpleado(
                        Integer.parseInt(txtCodigo.getText()),
                        txtDni.getText(),
                        objTipo.obtenerCodigoTipo(cbxTipoEmpleado.getSelectedItem().toString()),
                        txtNombres.getText(),
                        txtApePaterno.getText(),
                        txtApeMaterno.getText(),
                        estadoActivo,
                        contra2,
                        sexo,
                        txtTelefono.getText(),
                        fecReg,
                        fecBaj,
                        txtDireccion.getText(),
                        txtCorreo.getText(),
                        txtUser.getText()
                );

                if (rp == 1) {
                    JOptionPane.showMessageDialog(this, "Empleado modificado correctamente");
                    limpiarControles();
                    listarEmpleados();
                } else {
                    JOptionPane.showMessageDialog(this, "Código a modificar no existe");
                    limpiarControles();
                }
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }//GEN-LAST:event_btnModificarActionPerformed

    /**
     * @param args the command line arguments
     */

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnDarBaja;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnModificar;
    private javax.swing.JButton btnNuevo;
    private javax.swing.JButton btnSalir;
    private javax.swing.JComboBox<String> cbxSexo;
    private javax.swing.JComboBox<String> cbxTipoEmpleado;
    private javax.swing.JCheckBox chkEstado;
    private com.toedter.calendar.JDateChooser jDateFechaBaja;
    private com.toedter.calendar.JDateChooser jDateFechaReg;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSeparator jSeparator4;
    private javax.swing.JPanel pnlFondo;
    private javax.swing.JPasswordField pswContra1;
    private javax.swing.JPasswordField pswContra2;
    private javax.swing.JTable tblEmpleados;
    private javax.swing.JTextField txtApeMaterno;
    private javax.swing.JTextField txtApePaterno;
    private javax.swing.JTextField txtCodigo;
    private javax.swing.JTextField txtCorreo;
    private javax.swing.JTextField txtDireccion;
    private javax.swing.JTextField txtDni;
    private javax.swing.JTextField txtNombres;
    private javax.swing.JTextField txtTelefono;
    private javax.swing.JTextField txtUser;
    // End of variables declaration//GEN-END:variables
}
