import java.sql.*;

public class EjercicioRutina {

    int idEjercicio, idRutina, series, descansoSeg;
    String nombreEjercicio, repeticiones;

    public EjercicioRutina() {
    }
    
    public int borrar(Connection con) {
        String sql = "DELETE FROM ejercicios_rutina WHERE id_ejercicio = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idEjercicio);
            return ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Error al borrar ejercicio: " + e.getMessage());
            return 0;
        }
    }

    public EjercicioRutina(int idEjercicio, int idRutina, String nombreEjercicio, int series, String repeticiones, int descansoSeg) {
        this.idEjercicio = idEjercicio;
        this.idRutina = idRutina;
        this.nombreEjercicio = nombreEjercicio;
        this.series = series;
        this.repeticiones = repeticiones;
        this.descansoSeg = descansoSeg;
    }

    public int insertar(Connection con) {
        String sql = "INSERT INTO ejercicios_rutina (id_rutina, nombre_ejercicio, series, repeticiones, descanso_seg) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idRutina);
            ps.setString(2, nombreEjercicio);
            ps.setInt(3, series);
            ps.setString(4, repeticiones);
            ps.setInt(5, descansoSeg);
            return ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Error al insertar ejercicio: " + e.getMessage());
            return 0;
        }
    }

    public int actualizar(Connection con) {
        String sql = "UPDATE ejercicios_rutina SET nombre_ejercicio=?, series=?, repeticiones=?, descanso_seg=? WHERE id_ejercicio=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, nombreEjercicio);
            ps.setInt(2, series);
            ps.setString(3, repeticiones);
            ps.setInt(4, descansoSeg);
            ps.setInt(5, idEjercicio);
            return ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Error al actualizar ejercicio: " + e.getMessage());
            return 0;
        }
    }
}