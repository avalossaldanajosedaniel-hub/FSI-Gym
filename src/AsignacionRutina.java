import java.sql.*;

public class AsignacionRutina {

    static final String TODAS =
        "SELECT id_asignacion, id_socio, id_rutina, fecha_asignacion, estado FROM asignaciones_rutina";

    int idAsignacion, idSocio, idRutina;
    String estado;

    public AsignacionRutina() {
    }
    
    public int borrar(Connection con) {
        String sql = "DELETE FROM asignaciones_rutina WHERE id_asignacion = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idAsignacion);
            return ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Error al borrar asignación: " + e.getMessage());
            return 0;
        }
    }

    public AsignacionRutina(int idAsignacion, int idSocio, int idRutina, String estado) {
        this.idAsignacion = idAsignacion;
        this.idSocio = idSocio;
        this.idRutina = idRutina;
        this.estado = estado;
    }

    public int asignar(Connection con) {
        String sql = "INSERT INTO asignaciones_rutina (id_socio, id_rutina, fecha_asignacion, estado) VALUES (?, ?, CURDATE(), ?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idSocio);
            ps.setInt(2, idRutina);
            ps.setString(3, estado);
            return ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Error al asignar rutina: " + e.getMessage());
            return 0;
        }
    }

    public int actualizarEstado(Connection con) {
        String sql = "UPDATE asignaciones_rutina SET estado = ? WHERE id_asignacion = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, estado);
            ps.setInt(2, idAsignacion);
            return ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Error al actualizar estado: " + e.getMessage());
            return 0;
        }
    }
}