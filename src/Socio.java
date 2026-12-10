import java.io.FileInputStream;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import javax.swing.ImageIcon;

/**
 * Modelo POO para gestionar los registros de socios y su cuenta de usuario asociada.
 */
public class Socio {

    int idSocio, idUsuario, idPlan;
    String nombreCompleto, fechaNacimiento, objetivo, fechaInicioPlan, fechaVencimientoPlan;
    String username, passwordHash;
    ImageIcon foto;

    public Socio() {
    }

    /**
     * Constructor para registrar un nuevo socio junto con su usuario de acceso.
     */
    public Socio(String username, String passwordHash, int idPlan, String nombreCompleto,
                 String fechaNacimiento, String objetivo, String fechaInicioPlan,
                 String fechaVencimientoPlan, ImageIcon foto) {
        this.username = username;
        this.passwordHash = passwordHash;
        this.idPlan = idPlan;
        this.nombreCompleto = nombreCompleto;
        this.fechaNacimiento = fechaNacimiento;
        this.objetivo = objetivo;
        this.fechaInicioPlan = fechaInicioPlan;
        this.fechaVencimientoPlan = fechaVencimientoPlan;
        this.foto = foto;
    }

    /**
     * Constructor para actualizar los datos de un socio existente.
     */
    public Socio(int idSocio, int idUsuario, int idPlan, String nombreCompleto,
                 String fechaNacimiento, String objetivo, String fechaInicioPlan,
                 String fechaVencimientoPlan, ImageIcon foto) {
        this.idSocio = idSocio;
        this.idUsuario = idUsuario;
        this.idPlan = idPlan;
        this.nombreCompleto = nombreCompleto;
        this.fechaNacimiento = fechaNacimiento;
        this.objetivo = objetivo;
        this.fechaInicioPlan = fechaInicioPlan;
        this.fechaVencimientoPlan = fechaVencimientoPlan;
        this.foto = foto;
    }

    private void setStringONull(PreparedStatement ps, int index, String valor, int sqlType) throws SQLException {
        if (valor == null || valor.trim().isEmpty()) {
            ps.setNull(index, sqlType);
        } else {
            ps.setString(index, valor.trim());
        }
    }

    private void asignarFoto(PreparedStatement ps, int index, Conexion cnx) throws SQLException {
        FileInputStream fis = (foto != null && cnx != null) ? cnx.ImagenBytes(foto) : null;
        if (fis != null) {
            ps.setBinaryStream(index, fis);
        } else {
            ps.setNull(index, Types.BLOB);
        }
    }

    private void restaurarAutoCommit(Connection con) {
        if (con != null) {
            try {
                con.setAutoCommit(true);
            } catch (SQLException ex) {
                System.out.println("Error al restaurar autoCommit: " + ex.getMessage());
            }
        }
    }

    private void hacerRollback(Connection con) {
        if (con != null) {
            try {
                con.rollback();
            } catch (SQLException ex) {
                System.out.println("Error al hacer rollback: " + ex.getMessage());
            }
        }
    }

    /**
     * Inserta el usuario con rol SOCIO (id_rol = 3) y el registro del socio en una transacción.
     */
    public int insertar(Connection con, Conexion cnx) {
        String sqlUsuario = "INSERT INTO usuarios (id_rol, username, password_hash, foto, activo) VALUES (3, ?, ?, ?, 1)";
        String sqlSocio = "INSERT INTO socios (id_usuario, id_plan, nombre_completo, fecha_nacimiento, objetivo, fecha_inicio_plan, fecha_vencimiento_plan) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try {
            con.setAutoCommit(false);

            int nuevoIdUsuario = 0;
            try (PreparedStatement psUsr = con.prepareStatement(sqlUsuario, Statement.RETURN_GENERATED_KEYS)) {
                psUsr.setString(1, username != null ? username.trim() : "");
                psUsr.setString(2, passwordHash != null ? passwordHash.trim() : "");
                asignarFoto(psUsr, 3, cnx);
                psUsr.executeUpdate();

                try (ResultSet rs = psUsr.getGeneratedKeys()) {
                    if (rs.next()) {
                        nuevoIdUsuario = rs.getInt(1);
                    }
                }
            }

            if (nuevoIdUsuario <= 0) {
                throw new SQLException("No se pudo obtener el id_usuario generado.");
            }
            this.idUsuario = nuevoIdUsuario;

            try (PreparedStatement psSoc = con.prepareStatement(sqlSocio, Statement.RETURN_GENERATED_KEYS)) {
                psSoc.setInt(1, nuevoIdUsuario);
                psSoc.setInt(2, idPlan);
                psSoc.setString(3, nombreCompleto != null ? nombreCompleto.trim() : "");
                setStringONull(psSoc, 4, fechaNacimiento, Types.DATE);
                setStringONull(psSoc, 5, objetivo, Types.VARCHAR);
                psSoc.setString(6, fechaInicioPlan != null ? fechaInicioPlan.trim() : "");
                psSoc.setString(7, fechaVencimientoPlan != null ? fechaVencimientoPlan.trim() : "");
                psSoc.executeUpdate();

                try (ResultSet rs = psSoc.getGeneratedKeys()) {
                    if (rs.next()) {
                        this.idSocio = rs.getInt(1);
                    }
                }
            }

            con.commit();
            return 1;
        } catch (Exception e) {
            hacerRollback(con);
            System.out.println("Error al insertar socio: " + e.getMessage());
            return 0;
        } finally {
            restaurarAutoCommit(con);
        }
    }

    /**
     * Actualiza los datos del socio y opcionalmente la foto de su cuenta de usuario.
     */
    public int actualizar(Connection con, Conexion cnx, boolean cambiarFoto) {
        String sqlSocio = "UPDATE socios SET id_plan=?, nombre_completo=?, fecha_nacimiento=?, objetivo=?, fecha_inicio_plan=?, fecha_vencimiento_plan=? WHERE id_socio=?";
        String sqlFoto = "UPDATE usuarios SET foto=? WHERE id_usuario=?";

        try {
            con.setAutoCommit(false);

            int filas;
            try (PreparedStatement psSoc = con.prepareStatement(sqlSocio)) {
                psSoc.setInt(1, idPlan);
                psSoc.setString(2, nombreCompleto != null ? nombreCompleto.trim() : "");
                setStringONull(psSoc, 3, fechaNacimiento, Types.DATE);
                setStringONull(psSoc, 4, objetivo, Types.VARCHAR);
                psSoc.setString(5, fechaInicioPlan != null ? fechaInicioPlan.trim() : "");
                psSoc.setString(6, fechaVencimientoPlan != null ? fechaVencimientoPlan.trim() : "");
                psSoc.setInt(7, idSocio);
                filas = psSoc.executeUpdate();
            }

            if (cambiarFoto && idUsuario > 0) {
                try (PreparedStatement psUsr = con.prepareStatement(sqlFoto)) {
                    asignarFoto(psUsr, 1, cnx);
                    psUsr.setInt(2, idUsuario);
                    psUsr.executeUpdate();
                }
            }

            con.commit();
            return filas > 0 ? 1 : 0;
        } catch (Exception e) {
            hacerRollback(con);
            System.out.println("Error al actualizar socio: " + e.getMessage());
            return 0;
        } finally {
            restaurarAutoCommit(con);
        }
    }

    /**
     * Actualiza únicamente los campos editables del propio socio (fecha de nacimiento, objetivo y foto).
     */
    public int actualizarPerfilPropio(Connection con, Conexion cnx, boolean cambiarFoto) {
        String sqlSocio = "UPDATE socios SET fecha_nacimiento=?, objetivo=? WHERE id_socio=?";
        String sqlFoto = "UPDATE usuarios SET foto=? WHERE id_usuario=?";

        try {
            con.setAutoCommit(false);

            int filas;
            try (PreparedStatement psSoc = con.prepareStatement(sqlSocio)) {
                setStringONull(psSoc, 1, fechaNacimiento, Types.DATE);
                setStringONull(psSoc, 2, objetivo, Types.VARCHAR);
                psSoc.setInt(3, idSocio);
                filas = psSoc.executeUpdate();
            }

            if (cambiarFoto && idUsuario > 0) {
                try (PreparedStatement psUsr = con.prepareStatement(sqlFoto)) {
                    asignarFoto(psUsr, 1, cnx);
                    psUsr.setInt(2, idUsuario);
                    psUsr.executeUpdate();
                }
            }

            con.commit();
            return filas > 0 ? 1 : 0;
        } catch (Exception e) {
            hacerRollback(con);
            System.out.println("Error al actualizar perfil propio del socio: " + e.getMessage());
            return 0;
        } finally {
            restaurarAutoCommit(con);
        }
    }

    /**
     * Elimina las asignaciones del socio, el registro de socios y su usuario asociado.
     */
    public int borrar(Connection con) {
        String sqlAsig = "DELETE FROM asignaciones_rutina WHERE id_socio = ?";
        String sqlSocio = "DELETE FROM socios WHERE id_socio = ?";
        String sqlUsuario = "DELETE FROM usuarios WHERE id_usuario = ?";

        try {
            con.setAutoCommit(false);

            try (PreparedStatement psAsig = con.prepareStatement(sqlAsig)) {
                psAsig.setInt(1, idSocio);
                psAsig.executeUpdate();
            }

            int filas;
            try (PreparedStatement psSoc = con.prepareStatement(sqlSocio)) {
                psSoc.setInt(1, idSocio);
                filas = psSoc.executeUpdate();
            }

            if (idUsuario > 0) {
                try (PreparedStatement psUsr = con.prepareStatement(sqlUsuario)) {
                    psUsr.setInt(1, idUsuario);
                    psUsr.executeUpdate();
                }
            }

            con.commit();
            return filas > 0 ? 1 : 0;
        } catch (Exception e) {
            hacerRollback(con);
            System.out.println("Error al borrar socio: " + e.getMessage());
            return 0;
        } finally {
            restaurarAutoCommit(con);
        }
    }

    /**
     * Ejecuta el procedimiento almacenado sp_renovar_plan_socio y devuelve estado y mensaje.
     */
    public static String[] renovarPlanSP(Connection con, int idSocio, int idPlan) {
        try (CallableStatement cs = con.prepareCall("{CALL sp_renovar_plan_socio(?, ?, ?, ?)}")) {
            cs.setInt(1, idSocio);
            cs.setInt(2, idPlan);
            cs.registerOutParameter(3, Types.INTEGER);
            cs.registerOutParameter(4, Types.VARCHAR);
            cs.execute();
            return new String[]{
                String.valueOf(cs.getInt(3)),
                cs.getString(4)
            };
        } catch (Exception e) {
            System.out.println("Error al ejecutar sp_renovar_plan_socio: " + e.getMessage());
            return new String[]{"0", "Error al renovar plan: " + e.getMessage()};
        }
    }

    /**
     * Ejecuta el procedimiento almacenado sp_actualizar_objetivo_socio y devuelve estado y mensaje.
     */
    public static String[] actualizarObjetivoSP(Connection con, int idSocio, String nuevoObjetivo) {
        try (CallableStatement cs = con.prepareCall("{CALL sp_actualizar_objetivo_socio(?, ?, ?, ?)}")) {
            cs.setInt(1, idSocio);
            cs.setString(2, nuevoObjetivo != null ? nuevoObjetivo.trim() : "");
            cs.registerOutParameter(3, Types.INTEGER);
            cs.registerOutParameter(4, Types.VARCHAR);
            cs.execute();
            return new String[]{
                String.valueOf(cs.getInt(3)),
                cs.getString(4)
            };
        } catch (Exception e) {
            System.out.println("Error al ejecutar sp_actualizar_objetivo_socio: " + e.getMessage());
            return new String[]{"0", "Error al actualizar objetivo: " + e.getMessage()};
        }
    }
}
