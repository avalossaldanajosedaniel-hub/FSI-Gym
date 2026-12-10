import java.sql.PreparedStatement;
import javax.swing.JOptionPane;


public class JF_Admin extends javax.swing.JFrame {

    Conexion cnx = new Conexion();
    String codigo;
    String id = ""; // id_usuario del usuario seleccionado en la tabla

    public JF_Admin(String codigo) {
        this.codigo = codigo;
        initComponents();
        setLocationRelativeTo(null);
        TUsuarios.setDefaultEditor(Object.class, null); // la tabla es solo de consulta

        if (cnx.conectar("localhost", "gimnasio", "root", "") == 1) {
            LUsuario.setText("Usuario: " + cnx.obtenerDato(String.format(Usuarios.nombre_usuario, codigo)));
            mostrar(Usuarios.todos);
        } else {
            JOptionPane.showMessageDialog(this, "Sin conexión. La ventana se cerrará...");
            System.exit(0);
        }

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("MAMAGYM - Administrador");
        setResizable(false);
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        LUsuario = new javax.swing.JLabel();
        jToolBar1 = new javax.swing.JToolBar();
        BRegistrar = new javax.swing.JButton();
        BModificar = new javax.swing.JButton();
        BEliminar = new javax.swing.JButton();
        BLimpiar = new javax.swing.JButton();
        jSeparator1 = new javax.swing.JToolBar.Separator();
        TBuscar = new javax.swing.JTextField();
        CBFiltroRol = new javax.swing.JComboBox<>();
        BBuscar = new javax.swing.JButton();
        jSeparator2 = new javax.swing.JToolBar.Separator();
        BRegresar = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        TUsuario = new javax.swing.JTextField();
        TClave = new javax.swing.JPasswordField();
        CBRol = new javax.swing.JComboBox<>();
        CBEstado = new javax.swing.JComboBox<>();
        TNombre = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        TEspecialidad = new javax.swing.JTextField();
        TTelefono = new javax.swing.JTextField();
        TSalario = new javax.swing.JTextField();
        CBPlan = new javax.swing.JComboBox<>();
        TObjetivo = new javax.swing.JTextField();
        LNota = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        TUsuarios = new javax.swing.JTable();
        LTotal = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("MAMAGYM - Administrador");
        setResizable(false);

        jPanel1.setBackground(new java.awt.Color(0, 51, 102));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 204));
        jLabel1.setText("Ventana del Administrador");

        jLabel12.setForeground(new java.awt.Color(255, 255, 255));
        jLabel12.setText("MAMAGYM - Administración de Usuarios");

        LUsuario.setForeground(new java.awt.Color(255, 255, 255));
        LUsuario.setText("Usuario:");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1)
                    .addComponent(jLabel12))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(LUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(22, 22, 22))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel12)
                .addContainerGap(12, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(LUsuario)
                .addGap(21, 21, 21))
        );

        jToolBar1.setRollover(true);

        BRegistrar.setText("REGISTRAR");
        BRegistrar.setFocusable(false);
        BRegistrar.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        BRegistrar.setMaximumSize(new java.awt.Dimension(95, 40));
        BRegistrar.setMinimumSize(new java.awt.Dimension(95, 40));
        BRegistrar.setPreferredSize(new java.awt.Dimension(95, 40));
        BRegistrar.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        BRegistrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BRegistrarActionPerformed(evt);
            }
        });
        jToolBar1.add(BRegistrar);

        BModificar.setText("MODIFICAR");
        BModificar.setFocusable(false);
        BModificar.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        BModificar.setMaximumSize(new java.awt.Dimension(95, 40));
        BModificar.setMinimumSize(new java.awt.Dimension(95, 40));
        BModificar.setPreferredSize(new java.awt.Dimension(95, 40));
        BModificar.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        BModificar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BModificarActionPerformed(evt);
            }
        });
        jToolBar1.add(BModificar);

        BEliminar.setText("ELIMINAR");
        BEliminar.setFocusable(false);
        BEliminar.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        BEliminar.setMaximumSize(new java.awt.Dimension(95, 40));
        BEliminar.setMinimumSize(new java.awt.Dimension(95, 40));
        BEliminar.setPreferredSize(new java.awt.Dimension(95, 40));
        BEliminar.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        BEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BEliminarActionPerformed(evt);
            }
        });
        jToolBar1.add(BEliminar);

        BLimpiar.setText("LIMPIAR");
        BLimpiar.setFocusable(false);
        BLimpiar.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        BLimpiar.setMaximumSize(new java.awt.Dimension(95, 40));
        BLimpiar.setMinimumSize(new java.awt.Dimension(95, 40));
        BLimpiar.setPreferredSize(new java.awt.Dimension(95, 40));
        BLimpiar.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        BLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BLimpiarActionPerformed(evt);
            }
        });
        jToolBar1.add(BLimpiar);
        jToolBar1.add(jSeparator1);

        TBuscar.setToolTipText("Buscar por usuario o nombre");
        TBuscar.setMaximumSize(new java.awt.Dimension(210, 30));
        TBuscar.setMinimumSize(new java.awt.Dimension(210, 30));
        TBuscar.setPreferredSize(new java.awt.Dimension(210, 30));
        jToolBar1.add(TBuscar);

        CBFiltroRol.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Todos", "ADMIN", "ENTRENADOR", "SOCIO" }));
        CBFiltroRol.setToolTipText("Filtrar por rol");
        CBFiltroRol.setMaximumSize(new java.awt.Dimension(120, 30));
        CBFiltroRol.setMinimumSize(new java.awt.Dimension(120, 30));
        CBFiltroRol.setPreferredSize(new java.awt.Dimension(120, 30));
        jToolBar1.add(CBFiltroRol);

        BBuscar.setText("BUSCAR");
        BBuscar.setFocusable(false);
        BBuscar.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        BBuscar.setMaximumSize(new java.awt.Dimension(85, 40));
        BBuscar.setMinimumSize(new java.awt.Dimension(85, 40));
        BBuscar.setPreferredSize(new java.awt.Dimension(85, 40));
        BBuscar.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        BBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BBuscarActionPerformed(evt);
            }
        });
        jToolBar1.add(BBuscar);
        jToolBar1.add(jSeparator2);

        BRegresar.setText("Regresar");
        BRegresar.setFocusable(false);
        BRegresar.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        BRegresar.setMaximumSize(new java.awt.Dimension(85, 40));
        BRegresar.setMinimumSize(new java.awt.Dimension(85, 40));
        BRegresar.setPreferredSize(new java.awt.Dimension(85, 40));
        BRegresar.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        BRegresar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BRegresarActionPerformed(evt);
            }
        });
        jToolBar1.add(BRegresar);

        jLabel2.setText("Usuario:");

        jLabel3.setText("Contraseña:");

        jLabel4.setText("Rol:");

        jLabel5.setText("Estado:");

        jLabel6.setText("Nombre completo:");

        CBRol.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "SOCIO", "ENTRENADOR", "ADMIN" }));

        CBEstado.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Activo", "Inactivo" }));

        jLabel7.setText("Especialidad:");

        jLabel8.setText("Teléfono:");

        jLabel9.setText("Salario:");

        jLabel10.setText("Plan:");

        jLabel11.setText("Objetivo:");

        CBPlan.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "1 - Mensual Básico", "2 - Trimestral Fit", "3 - Semestral Fuerza", "4 - Anual Élite" }));

        LNota.setFont(new java.awt.Font("Segoe UI", 2, 11)); // NOI18N
        LNota.setForeground(new java.awt.Color(102, 102, 102));
        LNota.setText("Entrenador: llena nombre, especialidad, teléfono y salario.   Socio: llena nombre, plan y objetivo.");

        TUsuarios.setModel(new javax.swing.table.DefaultTableModel(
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
        TUsuarios.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TUsuariosMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(TUsuarios);

        LTotal.setText("Haz clic en un usuario de la tabla para modificarlo.");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jToolBar1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 740, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3)
                            .addComponent(jLabel4)
                            .addComponent(jLabel5)
                            .addComponent(jLabel6))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(TUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(TClave, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(CBRol, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(CBEstado, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(TNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(40, 40, 40)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel7)
                            .addComponent(jLabel8)
                            .addComponent(jLabel9)
                            .addComponent(jLabel10)
                            .addComponent(jLabel11))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(TEspecialidad, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(TTelefono, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(TSalario, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(CBPlan, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(TObjetivo, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(LNota)
                    .addComponent(LTotal))
                .addContainerGap(30, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jToolBar1, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(TUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel7)
                    .addComponent(TEspecialidad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(TClave, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel8)
                    .addComponent(TTelefono, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(CBRol, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel9)
                    .addComponent(TSalario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(CBEstado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel10)
                    .addComponent(CBPlan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(TNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel11)
                    .addComponent(TObjetivo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(LNota)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 240, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(LTotal)
                .addContainerGap(15, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    // Quita comillas y diagonales para que no rompan la consulta
    private String limpiar(String texto) {
        return texto.replace("'", "").replace("\\", "").trim();
    }

    private void mostrar(String consulta) {
        cnx.entablar(consulta, TUsuarios);
    }

    private String valor(int fila, int columna) {
        Object dato = TUsuarios.getValueAt(fila, columna);
        return dato == null ? "" : dato.toString();
    }

    private void limpiarCampos() {
        id = "";
        TUsuario.setText("");
        TClave.setText("");
        TNombre.setText("");
        TEspecialidad.setText("");
        TTelefono.setText("");
        TSalario.setText("");
        TObjetivo.setText("");
        CBRol.setSelectedIndex(0);
        CBEstado.setSelectedIndex(0);
        CBPlan.setSelectedIndex(0);
        CBRol.setEnabled(true);
    }

    private boolean datosValidos() {
        String rol = CBRol.getSelectedItem().toString();
        if (TUsuario.getText().trim().isEmpty() || TClave.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Llene el usuario y la contraseña");
            return false;
        }
        if (!rol.equals("ADMIN") && TNombre.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Llene el nombre completo");
            return false;
        }
        if (rol.equals("ENTRENADOR") && (TEspecialidad.getText().trim().isEmpty()
                || !TSalario.getText().trim().matches("[0-9]+(\\.[0-9]+)?"))) {
            JOptionPane.showMessageDialog(this, "Llene la especialidad y un salario válido (ej. 15000.00)");
            return false;
        }
        return true;
    }

    private Usuarios leerUsuario() {
        return new Usuarios(id, TUsuario.getText().trim(), TClave.getText().trim(),
                CBRol.getSelectedItem().toString(), CBEstado.getSelectedItem().toString(),
                TNombre.getText().trim(), TEspecialidad.getText().trim(), TTelefono.getText().trim(),
                TSalario.getText().trim(), CBPlan.getSelectedItem().toString().split(" - ")[0],
                TObjetivo.getText().trim());
    }

    // Entrenadores y administradores: primero su registro en entrenadores (si lo tiene) y luego el usuario
    private int borrar(String id) {
        int resultado = 0;
        try {
            PreparedStatement ps = cnx.con.prepareStatement("DELETE FROM entrenadores WHERE id_usuario = ?");
            ps.setString(1, id);
            ps.executeUpdate();

            ps = cnx.con.prepareStatement("DELETE FROM usuarios WHERE id_usuario = ?");
            ps.setString(1, id);
            return ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            return resultado;
        }
    }

    private void BRegistrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BRegistrarActionPerformed
        if (!datosValidos()) {
            return;
        }
        Usuarios u = leerUsuario();
        if (u.insertar(cnx.con) == 1) {
            JOptionPane.showMessageDialog(this, "Usuario registrado");
            mostrar(Usuarios.todos);
            limpiarCampos();
        } else {
            JOptionPane.showMessageDialog(this, "No se pudo registrar. Revise que el usuario no exista.");
        }
    }//GEN-LAST:event_BRegistrarActionPerformed

    private void BModificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BModificarActionPerformed
        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Seleccione un usuario de la tabla");
            return;
        }
        if (!datosValidos()) {
            return;
        }
        Usuarios u = leerUsuario();
        if (u.actualizar(cnx.con) == 1) {
            JOptionPane.showMessageDialog(this, "Usuario modificado");
            mostrar(Usuarios.todos);
            limpiarCampos();
        } else {
            JOptionPane.showMessageDialog(this, "No se pudo modificar. Revise que el usuario no exista.");
        }
    }//GEN-LAST:event_BModificarActionPerformed

    private void BEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BEliminarActionPerformed
        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Seleccione un usuario de la tabla");
            return;
        }
        if (id.equals(codigo)) {
            JOptionPane.showMessageDialog(this, "No puede eliminar el usuario con el que inició sesión");
            return;
        }
        int resp = JOptionPane.showConfirmDialog(this, "¿Eliminar el usuario \"" + TUsuario.getText() + "\"?",
                "Eliminar usuario", JOptionPane.YES_NO_OPTION);
        if (resp != JOptionPane.YES_OPTION) {
            return;
        }

        int resultado;
        String idSocio = cnx.obtenerDato(String.format("SELECT id_socio FROM socios WHERE id_usuario = '%s'", id));
        if (!idSocio.isEmpty()) {
            // los socios se borran con su clase (asignaciones, socio y usuario)
            Socio s = new Socio();
            s.idSocio = Integer.parseInt(idSocio);
            s.idUsuario = Integer.parseInt(id);
            resultado = s.borrar(cnx.con);
        } else {
            resultado = borrar(id);
        }

        if (resultado == 1) {
            JOptionPane.showMessageDialog(this, "Usuario eliminado");
            mostrar(Usuarios.todos);
            limpiarCampos();
        } else {
            JOptionPane.showMessageDialog(this, "No se pudo eliminar. Si es un entrenador con rutinas registradas, "
                    + "márquelo como \"Inactivo\" con MODIFICAR.");
        }
    }//GEN-LAST:event_BEliminarActionPerformed

    private void BLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BLimpiarActionPerformed
        limpiarCampos();
    }//GEN-LAST:event_BLimpiarActionPerformed

    private void BBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BBuscarActionPerformed
        String texto = limpiar(TBuscar.getText());
        String rol = CBFiltroRol.getSelectedItem().toString();
        if (texto.isEmpty() && rol.equals("Todos")) {
            mostrar(Usuarios.todos);
        } else {
            mostrar(String.format(Usuarios.buscar, texto, texto, texto, rol, rol));
        }
    }//GEN-LAST:event_BBuscarActionPerformed

    private void TUsuariosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TUsuariosMouseClicked
        int f = TUsuarios.getSelectedRow();
        if (f < 0) {
            return;
        }
        id = valor(f, 0);
        TUsuario.setText(valor(f, 1));
        TClave.setText(valor(f, 2));
        CBRol.setSelectedItem(valor(f, 3));
        CBRol.setEnabled(false); // el rol de un usuario existente no se cambia
        CBEstado.setSelectedItem(valor(f, 4));
        TNombre.setText(valor(f, 5));
        TEspecialidad.setText(valor(f, 6));
        TTelefono.setText(valor(f, 7));
        TSalario.setText(valor(f, 8));
        CBPlan.setSelectedItem(valor(f, 9));
        TObjetivo.setText(valor(f, 10));
    }//GEN-LAST:event_TUsuariosMouseClicked

    private void BRegresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BRegresarActionPerformed
        cnx.desconectar();              // cierra la conexión de esta ventana
        this.dispose();                 // cierra la ventana del administrador
        new FAcceso().setVisible(true); // vuelve al login
    }//GEN-LAST:event_BRegresarActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        new JF_Admin("1").setVisible(true);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BBuscar;
    private javax.swing.JButton BEliminar;
    private javax.swing.JButton BLimpiar;
    private javax.swing.JButton BModificar;
    private javax.swing.JButton BRegistrar;
    private javax.swing.JButton BRegresar;
    private javax.swing.JComboBox<String> CBEstado;
    private javax.swing.JComboBox<String> CBFiltroRol;
    private javax.swing.JComboBox<String> CBPlan;
    private javax.swing.JComboBox<String> CBRol;
    private javax.swing.JLabel LNota;
    private javax.swing.JLabel LTotal;
    private javax.swing.JLabel LUsuario;
    private javax.swing.JTextField TBuscar;
    private javax.swing.JPasswordField TClave;
    private javax.swing.JTextField TEspecialidad;
    private javax.swing.JTextField TNombre;
    private javax.swing.JTextField TObjetivo;
    private javax.swing.JTextField TSalario;
    private javax.swing.JTextField TTelefono;
    private javax.swing.JTextField TUsuario;
    private javax.swing.JTable TUsuarios;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JToolBar.Separator jSeparator1;
    private javax.swing.JToolBar.Separator jSeparator2;
    private javax.swing.JToolBar jToolBar1;
    // End of variables declaration//GEN-END:variables
}
