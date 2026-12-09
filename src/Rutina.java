import java.sql.*;
import javax.swing.ImageIcon;

public class Rutina {

    static final String TODOS =
        "SELECT id_rutina, id_entrenador, nombre_rutina, nivel, duracion_semanas, imagen_referencia FROM rutinas";

    int idRutina, idEntrenador, duracionSemanas;
    String nombreRutina, nivel;
    ImageIcon imagen;

    public Rutina() {
    }

    public Rutina(int idRutina, int idEntrenador, String nombreRutina, String nivel, int duracionSemanas, ImageIcon imagen) {
        this.idRutina = idRutina;
        this.idEntrenador = idEntrenador;
        this.nombreRutina = nombreRutina;
        this.nivel = nivel;
        this.duracionSemanas = duracionSemanas;
        this.imagen = imagen;
    }

    public int insertar(Connection con, Conexion cnx) {
        String sql = "INSERT INTO rutinas (id_entrenador, nombre_rutina, nivel, duracion_semanas, imagen_referencia) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idEntrenador);
            ps.setString(2, nombreRutina);
            ps.setString(3, nivel);
            ps.setInt(4, duracionSemanas);
            if (imagen != null) {
                ps.setBinaryStream(5, cnx.ImagenBytes(imagen));
            } else {
                ps.setNull(5, Types.BLOB);
            }
            return ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Error al insertar rutina: " + e.getMessage());
            return 0;
        }
    }

    public int actualizar(Connection con, Conexion cnx, boolean cambiarImagen) {
        String sql = cambiarImagen
            ? "UPDATE rutinas SET nombre_rutina=?, nivel=?, duracion_semanas=?, imagen_referencia=? WHERE id_rutina=?"
            : "UPDATE rutinas SET nombre_rutina=?, nivel=?, duracion_semanas=? WHERE id_rutina=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, nombreRutina);
            ps.setString(2, nivel);
            ps.setInt(3, duracionSemanas);
            if (cambiarImagen) {
                if (imagen != null) {
                    ps.setBinaryStream(4, cnx.ImagenBytes(imagen));
                } else {
                    ps.setNull(4, Types.BLOB);
                }
                ps.setInt(5, idRutina);
            } else {
                ps.setInt(4, idRutina);
            }
            return ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Error al actualizar rutina: " + e.getMessage());
            return 0;
        }
    }
    
    public int borrar(Connection con) {
        String sql = "DELETE FROM rutinas WHERE id_rutina = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idRutina);
            return ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Error al borrar rutina: " + e.getMessage());
            return 0;
        }
    }
}