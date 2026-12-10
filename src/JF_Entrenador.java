
import java.io.File;
import java.util.logging.Logger;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class JF_Entrenador extends javax.swing.JFrame {

    private static final Logger logger = Logger.getLogger(JF_Entrenador.class.getName());

    private Conexion cnx;
    private ImageIcon imagenRutina;
    private boolean imagenModificada = false;
    private Integer idRutinaSeleccionada = null;
    private Integer idEjercicioSeleccionado = null;
    private int idUsuarioActual;
    private int idEntrenadorActual = -1;

    private static final String SQL_RUTINAS
            = "SELECT id_rutina, id_entrenador, nombre_rutina, nivel, duracion_semanas, imagen_referencia FROM rutinas WHERE id_entrenador = ";

    public JF_Entrenador() {
        this(null, 2);
    }

    public JF_Entrenador(Conexion conexionExistente, int idUsuarioEntrenador) {
        initComponents();
        setLocationRelativeTo(this);

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(
                new String[]{"Principiante", "Intermedio", "Avanzado"}
        ));
        cmbEstadoAsignacion.setModel(new javax.swing.DefaultComboBoxModel<>(
                new String[]{"Activa", "Completada", "Pausada"}
        ));
        spnSemanasRutina.setModel(new javax.swing.SpinnerNumberModel(4, 1, 52, 1));
        spnSeries.setModel(new javax.swing.SpinnerNumberModel(3, 1, 20, 1));
        spnDescanso.setModel(new javax.swing.SpinnerNumberModel(60, 0, 600, 15));
        tablaRutinas.setRowHeight(90);

        if (conexionExistente != null && conexionExistente.con != null) {
            this.cnx = conexionExistente;
        } else {
            this.cnx = new Conexion();
            if (this.cnx.conectar("localhost", "gimnasio", "root", "") != 1) {
                JOptionPane.showMessageDialog(this, "No se pudo conectar a la BD gimnasio");
                System.exit(0);
            }
        }

        this.idUsuarioActual = idUsuarioEntrenador;
        this.idEntrenadorActual = resolverIdEntrenador(idUsuarioEntrenador);

        if (this.idEntrenadorActual <= 0) {
            JOptionPane.showMessageDialog(this,
                    "El usuario no tiene un entrenador asociado.");
            dispose();
            return;
        }

        cargarTodo();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblInfoEntrenador = new javax.swing.JLabel();
        btnRefrescar = new javax.swing.JButton();
        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaRutinas = new javax.swing.JTable();
        txtNombreRutina = new javax.swing.JTextField();
        jComboBox1 = new javax.swing.JComboBox<>();
        spnSemanasRutina = new javax.swing.JSpinner();
        lblPreviewImagen = new javax.swing.JLabel();
        btnElegirImagen = new javax.swing.JButton();
        jToolBar1 = new javax.swing.JToolBar();
        btnConsultar = new javax.swing.JButton();
        btnInsertar = new javax.swing.JButton();
        btnActualizar = new javax.swing.JButton();
        BtnBorrarRutina = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        btnLimpiar = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        cmbRutinaEjercicios = new javax.swing.JComboBox<>();
        btnRefrescarEj = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jToolBar2 = new javax.swing.JToolBar();
        btnInsertarEj = new javax.swing.JButton();
        btnActualizarEj = new javax.swing.JButton();
        btneliminarEjr = new javax.swing.JButton();
        spnSeries = new javax.swing.JSpinner();
        txtNombreEjercicio = new javax.swing.JTextField();
        txtRepeticiones = new javax.swing.JTextField();
        spnDescanso = new javax.swing.JSpinner();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        btnLimpiarEj = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        cmbSocioAsignar = new javax.swing.JComboBox<>();
        cmbRutinaAsignar = new javax.swing.JComboBox<>();
        cmbEstadoAsignacion = new javax.swing.JComboBox<>();
        btnAsignar = new javax.swing.JButton();
        btnActualizarEstado = new javax.swing.JButton();
        jScrollPane3 = new javax.swing.JScrollPane();
        tablaAsignaciones = new javax.swing.JTable();
        BtnEliminarAsignacion = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jScrollPane4 = new javax.swing.JScrollPane();
        TablaEstadisticas = new javax.swing.JTable();
        jLabel5 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblInfoEntrenador.setText("Entrenador:");
        getContentPane().add(lblInfoEntrenador, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 6, -1, -1));

        btnRefrescar.setText("REFRESH");
        btnRefrescar.addActionListener(this::btnRefrescarActionPerformed);
        getContentPane().add(btnRefrescar, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 30, -1, -1));

        jTabbedPane1.setBackground(new java.awt.Color(0, 204, 204));

        tablaRutinas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        tablaRutinas.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                tablaRutinasMousePressed(evt);
            }
        });
        jScrollPane1.setViewportView(tablaRutinas);

        txtNombreRutina.setText("Nombre Rutina");

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Principiante", "Intermedio", "Avazado" }));

        lblPreviewImagen.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblPreviewImagen.setText("imagen");

        btnElegirImagen.setText("Elegir IMG");
        btnElegirImagen.addActionListener(this::btnElegirImagenActionPerformed);

        jToolBar1.setRollover(true);

        btnConsultar.setText("CONSULTAR");
        btnConsultar.setFocusable(false);
        btnConsultar.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnConsultar.addActionListener(this::btnConsultarActionPerformed);
        jToolBar1.add(btnConsultar);

        btnInsertar.setText("INSERTAR");
        btnInsertar.setFocusable(false);
        btnInsertar.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnInsertar.addActionListener(this::btnInsertarActionPerformed);
        jToolBar1.add(btnInsertar);

        btnActualizar.setText("ACTUALIZAR");
        btnActualizar.setFocusable(false);
        btnActualizar.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnActualizar.addActionListener(this::btnActualizarActionPerformed);
        jToolBar1.add(btnActualizar);

        BtnBorrarRutina.setText("ELIMINAR");
        BtnBorrarRutina.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        BtnBorrarRutina.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        BtnBorrarRutina.addActionListener(this::BtnBorrarRutinaActionPerformed);
        jToolBar1.add(BtnBorrarRutina);

        jLabel3.setText("SEMANAS DE RUTINA");

        btnLimpiar.setText("LIMPIAR");
        btnLimpiar.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnLimpiar.addActionListener(this::btnLimpiarActionPerformed);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(6, 6, 6)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jToolBar1, javax.swing.GroupLayout.PREFERRED_SIZE, 711, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 711, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(txtNombreRutina, javax.swing.GroupLayout.PREFERRED_SIZE, 263, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnLimpiar))
                    .addComponent(jLabel3)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(156, 156, 156)
                        .addComponent(spnSemanasRutina, javax.swing.GroupLayout.PREFERRED_SIZE, 177, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(btnElegirImagen))
                    .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, 263, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblPreviewImagen, javax.swing.GroupLayout.PREFERRED_SIZE, 318, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(21, 21, 21))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtNombreRutina, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnLimpiar)))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(79, 79, 79)
                        .addComponent(jLabel3))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(36, 36, 36)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(spnSemanasRutina, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblPreviewImagen, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(112, 112, 112)
                        .addComponent(btnElegirImagen))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(36, 36, 36)
                        .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(140, 140, 140)
                        .addComponent(jToolBar1, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(9, 9, 9)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 329, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        jTabbedPane1.addTab("Rutinas e Imágenes", jPanel2);

        cmbRutinaEjercicios.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        btnRefrescarEj.setText("REFRESCAR");
        btnRefrescarEj.addActionListener(this::btnRefrescarEjActionPerformed);

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                jTable1MousePressed(evt);
            }
        });
        jScrollPane2.setViewportView(jTable1);

        jToolBar2.setRollover(true);

        btnInsertarEj.setText("INSERTAR");
        btnInsertarEj.setFocusable(false);
        btnInsertarEj.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnInsertarEj.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnInsertarEj.addActionListener(this::btnInsertarEjActionPerformed);
        jToolBar2.add(btnInsertarEj);

        btnActualizarEj.setText("ACTUALIZAR");
        btnActualizarEj.setFocusable(false);
        btnActualizarEj.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnActualizarEj.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnActualizarEj.addActionListener(this::btnActualizarEjActionPerformed);
        jToolBar2.add(btnActualizarEj);

        btneliminarEjr.setText("ELIMINAR");
        btneliminarEjr.setFocusable(false);
        btneliminarEjr.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btneliminarEjr.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btneliminarEjr.addActionListener(this::btneliminarEjrActionPerformed);
        jToolBar2.add(btneliminarEjr);

        txtNombreEjercicio.setText("TXT NOMBRE");

        txtRepeticiones.setText("REPS");

        jLabel1.setText("SERIES");

        jLabel2.setText("DESCANSO");

        btnLimpiarEj.setText("LIMPIAR");
        btnLimpiarEj.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnLimpiarEj.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnLimpiarEj.addActionListener(this::btnLimpiarEjActionPerformed);

        jLabel4.setText("REPS");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 730, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jToolBar2, javax.swing.GroupLayout.PREFERRED_SIZE, 717, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(txtNombreEjercicio, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 281, Short.MAX_VALUE)
                            .addComponent(cmbRutinaEjercicios, javax.swing.GroupLayout.Alignment.LEADING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(btnRefrescarEj)
                                .addGap(30, 30, 30)
                                .addComponent(jLabel1)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(spnSeries, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(jLabel4)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtRepeticiones, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel2)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(spnDescanso, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(31, 31, 31)
                        .addComponent(btnLimpiarEj)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(cmbRutinaEjercicios, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnRefrescarEj)
                        .addComponent(jLabel1)
                        .addComponent(spnSeries, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(btnLimpiarEj))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtNombreEjercicio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel2)
                        .addComponent(txtRepeticiones, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel4))
                    .addComponent(spnDescanso, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 186, Short.MAX_VALUE)
                .addComponent(jToolBar2, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 184, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(69, 69, 69))
        );

        jTabbedPane1.addTab("Ejercicios de Rutina", jPanel3);

        cmbSocioAsignar.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        cmbRutinaAsignar.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        cmbEstadoAsignacion.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        btnAsignar.setText("ASIGNAR");
        btnAsignar.addActionListener(this::btnAsignarActionPerformed);

        btnActualizarEstado.setText("ACTUALIZAR ESTADO");
        btnActualizarEstado.addActionListener(this::btnActualizarEstadoActionPerformed);

        tablaAsignaciones.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        tablaAsignaciones.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                tablaAsignacionesMousePressed(evt);
            }
        });
        jScrollPane3.setViewportView(tablaAsignaciones);

        BtnEliminarAsignacion.setText("Eliminar");
        BtnEliminarAsignacion.addActionListener(this::BtnEliminarAsignacionActionPerformed);

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 717, Short.MAX_VALUE)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(cmbSocioAsignar, 0, 166, Short.MAX_VALUE)
                            .addComponent(cmbRutinaAsignar, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(cmbEstadoAsignacion, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(36, 36, 36)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addComponent(btnActualizarEstado)
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addComponent(btnAsignar)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(BtnEliminarAsignacion)
                                .addGap(156, 156, 156))))))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cmbSocioAsignar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnAsignar)
                    .addComponent(BtnEliminarAsignacion))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cmbRutinaAsignar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnActualizarEstado))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cmbEstadoAsignacion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 261, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(185, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("Asignar a Socios", jPanel4);

        TablaEstadisticas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane4.setViewportView(TablaEstadisticas);

        jLabel5.setText("ESTADISTICAS DE ASIGNACIONES DE RUTINAS");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane4)
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(165, Short.MAX_VALUE)
                .addComponent(jLabel5)
                .addGap(226, 226, 226))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(31, Short.MAX_VALUE)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(54, 54, 54))
        );

        jTabbedPane1.addTab("ESTADISTICAS", jPanel1);

        getContentPane().add(jTabbedPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 60, 723, -1));

        jButton1.setText("Cerrar Sesion");
        jButton1.addActionListener(this::jButton1ActionPerformed);
        getContentPane().add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 10, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnRefrescarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefrescarActionPerformed
        // TODO add your handling code here:

        cargarTodo();
    }//GEN-LAST:event_btnRefrescarActionPerformed

    private void btnElegirImagenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnElegirImagenActionPerformed
        elegirImagen();
    }//GEN-LAST:event_btnElegirImagenActionPerformed

    private void btnConsultarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConsultarActionPerformed
        // TODO add your handling code here:

        cnx.entablar(
            SQL_RUTINAS + idEntrenadorActual,
            tablaRutinas,
            20, 40, 40
    );
    }//GEN-LAST:event_btnConsultarActionPerformed

    private void btnInsertarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnInsertarActionPerformed
        insertarRutina();
    }//GEN-LAST:event_btnInsertarActionPerformed

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarActionPerformed
        // TODO add your handling code here:

        actualizarRutina();

    }//GEN-LAST:event_btnActualizarActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        // TODO add your handling code here:

        limpiarRutina();
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnRefrescarEjActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefrescarEjActionPerformed
        // TODO add your handling code here:

        consultarEjercicios();
    }//GEN-LAST:event_btnRefrescarEjActionPerformed

    private void btnInsertarEjActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnInsertarEjActionPerformed
        // TODO add your handling code here:
        insertarEjercicio();
    }//GEN-LAST:event_btnInsertarEjActionPerformed

    private void btnActualizarEjActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarEjActionPerformed
        // TODO add your handling code here:

        actualizarEjercicio();
    }//GEN-LAST:event_btnActualizarEjActionPerformed

    private void btnLimpiarEjActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarEjActionPerformed
        // TODO add your handling code here:

        limpiarEjercicio();
    }//GEN-LAST:event_btnLimpiarEjActionPerformed

    private void btnAsignarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAsignarActionPerformed
        // TODO add your handling code here:

        asignarRutina();
    }//GEN-LAST:event_btnAsignarActionPerformed

    private void btnActualizarEstadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarEstadoActionPerformed
        // TODO add your handling code here:
        actualizarEstadoAsignacion();
    }//GEN-LAST:event_btnActualizarEstadoActionPerformed

    private void tablaRutinasMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tablaRutinasMousePressed
        // TODO add your handling code here:

        seleccionarRutinaTabla();
    }//GEN-LAST:event_tablaRutinasMousePressed

    private void jTable1MousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable1MousePressed
        // TODO add your handling code here:

        seleccionarEjercicioTabla();
    }//GEN-LAST:event_jTable1MousePressed

    private void tablaAsignacionesMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tablaAsignacionesMousePressed
        // TODO add your handling code here:
        seleccionarAsignacionTabla();
    }//GEN-LAST:event_tablaAsignacionesMousePressed

    private void BtnEliminarAsignacionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnEliminarAsignacionActionPerformed
        eliminarAsignacion();
    }//GEN-LAST:event_BtnEliminarAsignacionActionPerformed

    private void btneliminarEjrActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btneliminarEjrActionPerformed
        // TODO add your handling code here:

        eliminarEjercicio();
    }//GEN-LAST:event_btneliminarEjrActionPerformed

    private void BtnBorrarRutinaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnBorrarRutinaActionPerformed
        eliminarRutina();
    }//GEN-LAST:event_BtnBorrarRutinaActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
         cnx.desconectar();              // cierra la conexión de esta ventana
        this.dispose();                 // cierra la ventana del administrador
        new FAcceso().setVisible(true); // vuelve al login
    }//GEN-LAST:event_jButton1ActionPerformed

   private int resolverIdEntrenador(int idUsuario) {
    String sql = "SELECT e.id_entrenador "
            + "FROM entrenadores e "
            + "INNER JOIN usuarios u ON e.id_usuario = u.id_usuario "
            + "WHERE e.id_usuario = ? AND u.activo = 1";

    try (java.sql.PreparedStatement ps = cnx.con.prepareStatement(sql)) {
        ps.setInt(1, idUsuario);

        try (java.sql.ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                return rs.getInt("id_entrenador");
            }
        }
    } catch (Exception e) {
        System.out.println("Error al resolver entrenador: " + e.getMessage());
    }

    return -1;
}

    private void cargarTodo() {
        actualizarEtiquetaEntrenador();
        cnx.entablar(SQL_RUTINAS + idEntrenadorActual, tablaRutinas);
        cargarCombos();
        consultarEjercicios();
        consultarAsignaciones();
        consultarEstadisticasRutinas();
    }
    
    private void consultarEstadisticasRutinas() {
    String sql = "SELECT "
            + "a.id_rutina, "
            + "a.nombre_rutina, "
            + "a.nivel, "
            + "a.total_asignaciones "
            + "FROM v_asignaciones_por_rutina a "
            + "INNER JOIN rutinas r ON a.id_rutina = r.id_rutina "
            + "WHERE r.id_entrenador = " + idEntrenadorActual;

    cnx.entablar(sql, TablaEstadisticas, 20, 40, 40);
}

    private void actualizarEtiquetaEntrenador() {
        String sql = "SELECT nombre_completo, especialidad FROM entrenadores WHERE id_entrenador = ?";
        try (java.sql.PreparedStatement ps = cnx.con.prepareStatement(sql)) {
            ps.setInt(1, idEntrenadorActual);
            try (java.sql.ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    lblInfoEntrenador.setText("Entrenador: " + rs.getString("nombre_completo")
                            + " — " + rs.getString("especialidad"));
                }
            }
        } catch (Exception e) {
            System.out.println("Error al consultar entrenador: " + e.getMessage());
        }
    }

    private void cargarCombos() {
        cmbRutinaEjercicios.removeAllItems();
        cmbRutinaAsignar.removeAllItems();
        try (java.sql.PreparedStatement ps = cnx.con.prepareStatement(
        "SELECT id_rutina, nombre_rutina FROM rutinas "
        + "WHERE id_entrenador = ? ORDER BY id_rutina")) {

    ps.setInt(1, idEntrenadorActual);

    try (java.sql.ResultSet rs = ps.executeQuery()) {
        while (rs.next()) {
            String item = rs.getInt("id_rutina") + " - " + rs.getString("nombre_rutina");
            cmbRutinaEjercicios.addItem(item);
            cmbRutinaAsignar.addItem(item);
        }
    }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al cargar rutinas: " + e.getMessage());
        }

        cmbSocioAsignar.removeAllItems();
        try (java.sql.PreparedStatement ps = cnx.con.prepareStatement(
                "SELECT id_socio, nombre_completo FROM socios ORDER BY id_socio"); java.sql.ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                cmbSocioAsignar.addItem(rs.getInt("id_socio") + " - " + rs.getString("nombre_completo"));
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al cargar socios: " + e.getMessage());
        }
    }

    private int extraerId(Object itemCombo) {
        if (itemCombo == null) {
            return -1;
        }
        String texto = itemCombo.toString().split(" - ")[0].trim();
        return Integer.parseInt(texto);
    }

    private void seleccionarItemPorId(javax.swing.JComboBox<String> combo, int idBuscado) {
        if (combo == null || idBuscado <= 0) {
            return;
        }
        String prefijo = idBuscado + " - ";
        for (int i = 0; i < combo.getItemCount(); i++) {
            String item = combo.getItemAt(i);
            if (item != null && (item.startsWith(prefijo) || item.equals(String.valueOf(idBuscado)))) {
                combo.setSelectedIndex(i);
                return;
            }
        }
    }

    private void elegirImagen() {
        JFileChooser fc = new JFileChooser(System.getProperty("user.dir"));
        if (fc.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            File archivo = fc.getSelectedFile();
            imagenRutina = new ImageIcon(archivo.getPath());
            imagenModificada = true;
            lblPreviewImagen.setText("");
            lblPreviewImagen.setIcon(new ImageIcon(cnx.escalarImagen(imagenRutina.getImage(), 150, 120)));
        }
    }

    private void insertarRutina() {
    String nombre = txtNombreRutina.getText().trim();
    String nivel = jComboBox1.getSelectedItem().toString();
    int semanas = (Integer) spnSemanasRutina.getValue();

    if (nombre.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Escribe el nombre de la rutina.");
        return;
    }

    String sql = "{CALL sp_crear_rutina(?, ?, ?, ?, ?, ?, ?, ?)}";

    try (
        java.io.FileInputStream archivoImagen =
                imagenRutina != null ? cnx.ImagenBytes(imagenRutina) : null;
        java.sql.CallableStatement cs = cnx.con.prepareCall(sql)
    ) {
        cs.setInt(1, idUsuarioActual);
        cs.setString(2, nombre);
        cs.setString(3, nivel);
        cs.setInt(4, semanas);

        if (archivoImagen != null) {
            cs.setBinaryStream(5, archivoImagen);
        } else {
            cs.setNull(5, java.sql.Types.BLOB);
        }

        cs.registerOutParameter(6, java.sql.Types.INTEGER);
        cs.registerOutParameter(7, java.sql.Types.INTEGER);
        cs.registerOutParameter(8, java.sql.Types.VARCHAR);

        cs.execute();

        int idRutina = cs.getInt(6);
        int estado = cs.getInt(7);
        String mensaje = cs.getString(8);

        JOptionPane.showMessageDialog(this, mensaje);

        if (estado == 1) {
            limpiarRutina();
            cargarTodo();
        }

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this,
                "Error al registrar rutina: " + e.getMessage());
    }
}

  private void actualizarRutina() {
    if (idRutinaSeleccionada == null) {
        JOptionPane.showMessageDialog(this,
                "Selecciona una rutina en la tabla.");
        return;
    }

    String nombre = txtNombreRutina.getText().trim();
    String nivel = jComboBox1.getSelectedItem().toString();
    int semanas = (Integer) spnSemanasRutina.getValue();

    if (nombre.isEmpty()) {
        JOptionPane.showMessageDialog(this,
                "Escribe el nombre de la rutina.");
        return;
    }

    String sql = "{CALL sp_actualizar_rutina(?, ?, ?, ?, ?, ?, ?)}";

    try (java.sql.CallableStatement cs = cnx.con.prepareCall(sql)) {

        cs.setInt(1, idUsuarioActual);
        cs.setInt(2, idRutinaSeleccionada);
        cs.setString(3, nombre);
        cs.setString(4, nivel);
        cs.setInt(5, semanas);

        cs.registerOutParameter(6, java.sql.Types.INTEGER);
        cs.registerOutParameter(7, java.sql.Types.VARCHAR);

        cs.execute();

        int estado = cs.getInt(6);
        String mensaje = cs.getString(7);

        JOptionPane.showMessageDialog(this, mensaje);

        if (estado == 1) {
            limpiarRutina();
            cargarTodo();
        }

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this,
                "Error al actualizar rutina: " + e.getMessage());
    }
}

    private void seleccionarRutinaTabla() {
        int ren = tablaRutinas.getSelectedRow();
        if (ren < 0) {
            return;
        }
        DefaultTableModel m = (DefaultTableModel) tablaRutinas.getModel();
        idRutinaSeleccionada = Integer.parseInt(m.getValueAt(ren, 0).toString());
        txtNombreRutina.setText(m.getValueAt(ren, 2) != null ? m.getValueAt(ren, 2).toString() : "");
        jComboBox1.setSelectedItem(m.getValueAt(ren, 3) != null ? m.getValueAt(ren, 3).toString() : "Principiante");
        if (m.getValueAt(ren, 4) != null) {
            spnSemanasRutina.setValue(Integer.parseInt(m.getValueAt(ren, 4).toString()));
        }
        imagenModificada = false;
        Object valImg = m.getValueAt(ren, 5);
        if (valImg instanceof ImageIcon icon && icon.getIconWidth() > 0) {
            imagenRutina = icon;
            lblPreviewImagen.setText("");
            lblPreviewImagen.setIcon(new ImageIcon(cnx.escalarImagen(icon.getImage(), 150, 120)));
        } else {
            imagenRutina = null;
            lblPreviewImagen.setIcon(null);
            lblPreviewImagen.setText("Sin imagen");
        }
    }

    private void limpiarRutina() {
        idRutinaSeleccionada = null;
        imagenRutina = null;
        imagenModificada = false;
        txtNombreRutina.setText("");
        spnSemanasRutina.setValue(4);
        lblPreviewImagen.setIcon(null);
        lblPreviewImagen.setText("Sin imagen");
        tablaRutinas.clearSelection();
    }

    private void consultarEjercicios() {
        int idRut = extraerId(cmbRutinaEjercicios.getSelectedItem());
        if (idRut <= 0) {
            return;
        }
        String sql = "SELECT id_ejercicio, nombre_ejercicio, series, repeticiones, descanso_seg FROM ejercicios_rutina WHERE id_rutina = " + idRut;
        cnx.entablar(sql, jTable1, 20, 40, 40);
    }

    private void seleccionarEjercicioTabla() {
        int ren = jTable1.getSelectedRow();
        if (ren < 0) {
            return;
        }
        DefaultTableModel m = (DefaultTableModel) jTable1.getModel();
        idEjercicioSeleccionado = Integer.parseInt(m.getValueAt(ren, 0).toString());
        txtNombreEjercicio.setText(m.getValueAt(ren, 1) != null ? m.getValueAt(ren, 1).toString() : "");
        if (m.getValueAt(ren, 2) != null) {
            spnSeries.setValue(Integer.parseInt(m.getValueAt(ren, 2).toString()));
        }
        txtRepeticiones.setText(m.getValueAt(ren, 3) != null ? m.getValueAt(ren, 3).toString() : "");
        if (m.getValueAt(ren, 4) != null) {
            spnDescanso.setValue(Integer.parseInt(m.getValueAt(ren, 4).toString()));
        }
    }

   private void insertarEjercicio() {
    int idRut = extraerId(cmbRutinaEjercicios.getSelectedItem());
    String nombreEj = txtNombreEjercicio.getText().trim();
    String reps = txtRepeticiones.getText().trim();
    int series = (Integer) spnSeries.getValue();
    int descanso = (Integer) spnDescanso.getValue();

    if (idRut <= 0 || nombreEj.isEmpty() || reps.isEmpty()) {
        JOptionPane.showMessageDialog(this,
                "Completa los datos del ejercicio.");
        return;
    }

    String sql = "{CALL sp_agregar_ejercicio(?, ?, ?, ?, ?, ?, ?, ?)}";

    try (java.sql.CallableStatement cs = cnx.con.prepareCall(sql)) {

        cs.setInt(1, idUsuarioActual);
        cs.setInt(2, idRut);
        cs.setString(3, nombreEj);
        cs.setInt(4, series);
        cs.setString(5, reps);
        cs.setInt(6, descanso);

        cs.registerOutParameter(7, java.sql.Types.INTEGER);
        cs.registerOutParameter(8, java.sql.Types.VARCHAR);

        cs.execute();

        int estado = cs.getInt(7);
        String mensaje = cs.getString(8);

        JOptionPane.showMessageDialog(this, mensaje);

        if (estado == 1) {
            limpiarEjercicio();
            consultarEjercicios();
        }

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this,
                "Error al agregar ejercicio: " + e.getMessage());
    }
}

   private void actualizarEjercicio() {
    if (idEjercicioSeleccionado == null) {
        JOptionPane.showMessageDialog(this,
                "Selecciona un ejercicio de la tabla.");
        return;
    }

    String nombreEj = txtNombreEjercicio.getText().trim();
    String reps = txtRepeticiones.getText().trim();
    int series = (Integer) spnSeries.getValue();
    int descanso = (Integer) spnDescanso.getValue();

    if (nombreEj.isEmpty() || reps.isEmpty()) {
        JOptionPane.showMessageDialog(this,
                "Completa los datos del ejercicio.");
        return;
    }

    String sql = "{CALL sp_actualizar_ejercicio(?, ?, ?, ?, ?, ?, ?, ?)}";

    try (java.sql.CallableStatement cs = cnx.con.prepareCall(sql)) {

        cs.setInt(1, idUsuarioActual);
        cs.setInt(2, idEjercicioSeleccionado);
        cs.setString(3, nombreEj);
        cs.setInt(4, series);
        cs.setString(5, reps);
        cs.setInt(6, descanso);

        cs.registerOutParameter(7, java.sql.Types.INTEGER);
        cs.registerOutParameter(8, java.sql.Types.VARCHAR);

        cs.execute();

        int estado = cs.getInt(7);
        String mensaje = cs.getString(8);

        JOptionPane.showMessageDialog(this, mensaje);

        if (estado == 1) {
            limpiarEjercicio();
            consultarEjercicios();
        }

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this,
                "Error al actualizar ejercicio: " + e.getMessage());
    }
}

    private void limpiarEjercicio() {
        idEjercicioSeleccionado = null;
        txtNombreEjercicio.setText("");
        txtRepeticiones.setText("");
        spnSeries.setValue(3);
        spnDescanso.setValue(60);
        jTable1.clearSelection();
    }

    private void consultarAsignaciones() {
    String sql = "SELECT "
            + "a.id_asignacion, "
            + "a.id_socio, "
            + "a.id_rutina, "
            + "a.fecha_asignacion, "
            + "a.estado "
            + "FROM asignaciones_rutina a "
            + "INNER JOIN rutinas r ON a.id_rutina = r.id_rutina "
            + "WHERE r.id_entrenador = " + idEntrenadorActual;

    cnx.entablar(sql, tablaAsignaciones, 20, 40, 40);
}

    private void seleccionarAsignacionTabla() {
        int ren = tablaAsignaciones.getSelectedRow();
        if (ren < 0) {
            return;
        }
        DefaultTableModel m = (DefaultTableModel) tablaAsignaciones.getModel();
        seleccionarItemPorId(cmbSocioAsignar, Integer.parseInt(m.getValueAt(ren, 1).toString().trim()));
        seleccionarItemPorId(cmbRutinaAsignar, Integer.parseInt(m.getValueAt(ren, 2).toString().trim()));
        if (m.getValueAt(ren, 4) != null) {
            cmbEstadoAsignacion.setSelectedItem(m.getValueAt(ren, 4).toString().trim());
        }
    }

    private void asignarRutina() {
        int idSocio = extraerId(cmbSocioAsignar.getSelectedItem());
        int idRut = extraerId(cmbRutinaAsignar.getSelectedItem());
        if (idSocio <= 0 || idRut <= 0) {
            return;
        }
        AsignacionRutina asig = new AsignacionRutina(0, idSocio, idRut,
                cmbEstadoAsignacion.getSelectedItem().toString());

        if (asig.asignar(cnx.con) > 0) {
            JOptionPane.showMessageDialog(this, "Rutina asignada.");
            consultarAsignaciones();
        }
    }

    private void actualizarEstadoAsignacion() {
        int ren = tablaAsignaciones.getSelectedRow();
        if (ren < 0) {
            JOptionPane.showMessageDialog(this, "Selecciona una asignación en la tabla.");
            return;
        }
        int idAsig = Integer.parseInt(tablaAsignaciones.getModel().getValueAt(ren, 0).toString());
        AsignacionRutina asig = new AsignacionRutina(idAsig, 0, 0,
                cmbEstadoAsignacion.getSelectedItem().toString());

        if (asig.actualizarEstado(cnx.con) > 0) {
            JOptionPane.showMessageDialog(this, "Estado actualizado.");
            consultarAsignaciones();
        }
    }

    private void eliminarRutina() {
    if (idRutinaSeleccionada == null) {
        JOptionPane.showMessageDialog(this,
                "Selecciona una rutina en la tabla.");
        return;
    }

    int op = JOptionPane.showConfirmDialog(
            this,
            "¿Eliminar la rutina seleccionada?",
            "Confirmar eliminación",
            JOptionPane.YES_NO_OPTION
    );

    if (op != JOptionPane.YES_OPTION) {
        return;
    }

    String sql = "{CALL sp_eliminar_rutina(?, ?, ?, ?)}";

    try (java.sql.CallableStatement cs = cnx.con.prepareCall(sql)) {

        cs.setInt(1, idUsuarioActual);
        cs.setInt(2, idRutinaSeleccionada);

        cs.registerOutParameter(3, java.sql.Types.INTEGER);
        cs.registerOutParameter(4, java.sql.Types.VARCHAR);

        cs.execute();

        int estado = cs.getInt(3);
        String mensaje = cs.getString(4);

        JOptionPane.showMessageDialog(this, mensaje);

        if (estado == 1) {
            limpiarRutina();
            cargarTodo();
        }

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this,
                "Error al eliminar rutina: " + e.getMessage());
    }
}

    private void eliminarEjercicio() {
    if (idEjercicioSeleccionado == null) {
        JOptionPane.showMessageDialog(this,
                "Selecciona un ejercicio de la tabla.");
        return;
    }

    int op = JOptionPane.showConfirmDialog(
            this,
            "¿Eliminar el ejercicio seleccionado?",
            "Confirmar eliminación",
            JOptionPane.YES_NO_OPTION
    );

    if (op != JOptionPane.YES_OPTION) {
        return;
    }

    String sql = "{CALL sp_eliminar_ejercicio(?, ?, ?, ?)}";

    try (java.sql.CallableStatement cs = cnx.con.prepareCall(sql)) {

        cs.setInt(1, idUsuarioActual);
        cs.setInt(2, idEjercicioSeleccionado);

        cs.registerOutParameter(3, java.sql.Types.INTEGER);
        cs.registerOutParameter(4, java.sql.Types.VARCHAR);

        cs.execute();

        int estado = cs.getInt(3);
        String mensaje = cs.getString(4);

        JOptionPane.showMessageDialog(this, mensaje);

        if (estado == 1) {
            limpiarEjercicio();
            consultarEjercicios();
        }

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this,
                "Error al eliminar ejercicio: " + e.getMessage());
    }
}

    private void eliminarAsignacion() {
    int ren = tablaAsignaciones.getSelectedRow();

    if (ren < 0) {
        JOptionPane.showMessageDialog(this,
                "Selecciona una asignación en la tabla.");
        return;
    }

    int op = JOptionPane.showConfirmDialog(
            this,
            "¿Eliminar la asignación seleccionada?",
            "Confirmar",
            JOptionPane.YES_NO_OPTION
    );

    if (op != JOptionPane.YES_OPTION) {
        return;
    }

    int idAsig = Integer.parseInt(
            tablaAsignaciones.getModel().getValueAt(ren, 0).toString()
    );

    String sql = "DELETE a FROM asignaciones_rutina a "
            + "INNER JOIN rutinas r ON a.id_rutina = r.id_rutina "
            + "WHERE a.id_asignacion = ? "
            + "AND r.id_entrenador = ?";

    try (java.sql.PreparedStatement ps = cnx.con.prepareStatement(sql)) {

        ps.setInt(1, idAsig);
        ps.setInt(2, idEntrenadorActual);

        if (ps.executeUpdate() > 0) {
            JOptionPane.showMessageDialog(this,
                    "Asignación eliminada.");
            consultarAsignaciones();
        } else {
            JOptionPane.showMessageDialog(this,
                    "No se pudo eliminar. La asignación no pertenece a tus rutinas.");
        }

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this,
                "Error al eliminar asignación: " + e.getMessage());
    }
}

    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new JF_Entrenador().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BtnBorrarRutina;
    private javax.swing.JButton BtnEliminarAsignacion;
    private javax.swing.JTable TablaEstadisticas;
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnActualizarEj;
    private javax.swing.JButton btnActualizarEstado;
    private javax.swing.JButton btnAsignar;
    private javax.swing.JButton btnConsultar;
    private javax.swing.JButton btnElegirImagen;
    private javax.swing.JButton btnInsertar;
    private javax.swing.JButton btnInsertarEj;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnLimpiarEj;
    private javax.swing.JButton btnRefrescar;
    private javax.swing.JButton btnRefrescarEj;
    private javax.swing.JButton btneliminarEjr;
    private javax.swing.JComboBox<String> cmbEstadoAsignacion;
    private javax.swing.JComboBox<String> cmbRutinaAsignar;
    private javax.swing.JComboBox<String> cmbRutinaEjercicios;
    private javax.swing.JComboBox<String> cmbSocioAsignar;
    private javax.swing.JButton jButton1;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JToolBar jToolBar1;
    private javax.swing.JToolBar jToolBar2;
    private javax.swing.JLabel lblInfoEntrenador;
    private javax.swing.JLabel lblPreviewImagen;
    private javax.swing.JSpinner spnDescanso;
    private javax.swing.JSpinner spnSemanasRutina;
    private javax.swing.JSpinner spnSeries;
    private javax.swing.JTable tablaAsignaciones;
    private javax.swing.JTable tablaRutinas;
    private javax.swing.JTextField txtNombreEjercicio;
    private javax.swing.JTextField txtNombreRutina;
    private javax.swing.JTextField txtRepeticiones;
    // End of variables declaration//GEN-END:variables
}
