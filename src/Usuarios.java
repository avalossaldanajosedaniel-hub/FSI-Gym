import java.sql.*;

public class Usuarios {

    // Consulta base: usuario + su rol + sus datos de entrenador o socio (si los tiene)
    static String consulta = "SELECT u.id_usuario AS id, u.username AS usuario, u.password_hash AS clave, r.nombre_rol AS rol, "
            + "IF(u.activo = 1, 'Activo', 'Inactivo') AS estado, "
            + "IFNULL(e.nombre_completo, IFNULL(s.nombre_completo, '')) AS nombre, "
            + "IFNULL(e.especialidad, '') AS especialidad, IFNULL(e.telefono, '') AS telefono, IFNULL(e.salario, '') AS salario, "
            + "IFNULL(CONCAT(p.id_plan, ' - ', p.nombre_plan), '') AS plan, IFNULL(s.objetivo, '') AS objetivo "
            + "FROM usuarios u JOIN roles r ON r.id_rol = u.id_rol "
            + "LEFT JOIN entrenadores e ON e.id_usuario = u.id_usuario "
            + "LEFT JOIN socios s ON s.id_usuario = u.id_usuario "
            + "LEFT JOIN planes p ON p.id_plan = s.id_plan";

    static String todos = consulta + " ORDER BY u.id_usuario";

    static String buscar = consulta + " WHERE (u.username LIKE '%%%s%%' OR e.nombre_completo LIKE '%%%s%%' OR s.nombre_completo LIKE '%%%s%%') "
            + "AND ('%s' = 'Todos' OR r.nombre_rol = '%s') ORDER BY u.id_usuario";

    static String nombre_usuario = "SELECT username FROM usuarios WHERE id_usuario = '%s'";

    String id, usuario, clave, rol, estado, nombre, especialidad, telefono, salario, plan, objetivo;

    public Usuarios() {
    }

    public Usuarios(String id, String usuario, String clave, String rol, String estado, String nombre,
            String especialidad, String telefono, String salario, String plan, String objetivo) {
        this.id = id;
        this.usuario = usuario;
        this.clave = clave;
        this.rol = rol;
        this.estado = estado;
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.telefono = telefono;
        this.salario = salario;
        this.plan = plan;
        this.objetivo = objetivo;
    }

    public int insertar(Connection con){
        int resultado=0;
        try {
            String sql = "INSERT INTO usuarios (id_rol, username, password_hash, activo) "
                    + "VALUES ((SELECT id_rol FROM roles WHERE nombre_rol = ?), ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, rol);
            ps.setString(2, usuario);
            ps.setString(3, clave);
            ps.setInt(4, estado.equals("Activo") ? 1 : 0);
            resultado = ps.executeUpdate();

            // Si es entrenador también se guarda en la tabla entrenadores
            if (rol.equals("ENTRENADOR")) {
                sql = "INSERT INTO entrenadores (id_usuario, nombre_completo, especialidad, telefono, salario) "
                        + "VALUES ((SELECT id_usuario FROM usuarios WHERE username = ?), ?, ?, ?, ?)";
                ps = con.prepareStatement(sql);
                ps.setString(1, usuario);
                ps.setString(2, nombre);
                ps.setString(3, especialidad);
                ps.setString(4, telefono);
                ps.setString(5, salario);
                ps.executeUpdate();
            }

            // Si es socio también se guarda en la tabla socios (el plan empieza hoy)
            if (rol.equals("SOCIO")) {
                sql = "INSERT INTO socios (id_usuario, id_plan, nombre_completo, objetivo, fecha_inicio_plan, fecha_vencimiento_plan) "
                        + "SELECT (SELECT id_usuario FROM usuarios WHERE username = ?), id_plan, ?, ?, CURDATE(), "
                        + "DATE_ADD(CURDATE(), INTERVAL duracion_dias DAY) FROM planes WHERE id_plan = ?";
                ps = con.prepareStatement(sql);
                ps.setString(1, usuario);
                ps.setString(2, nombre);
                ps.setString(3, objetivo);
                ps.setString(4, plan);
                ps.executeUpdate();
            }
            return resultado;

        } catch (Exception e) {
            System.out.println("error: "+e.getMessage());
            return resultado;
        }
    }

    public int actualizar(Connection con){
        int resultado =0;
        try {
            String sql = "UPDATE usuarios SET username = ?, password_hash = ?, activo = ? WHERE id_usuario = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, usuario);
            ps.setString(2, clave);
            ps.setInt(3, estado.equals("Activo") ? 1 : 0);
            ps.setString(4, id);
            resultado = ps.executeUpdate();

            if (rol.equals("ENTRENADOR")) {
                sql = "UPDATE entrenadores SET nombre_completo = ?, especialidad = ?, telefono = ?, salario = ? WHERE id_usuario = ?";
                ps = con.prepareStatement(sql);
                ps.setString(1, nombre);
                ps.setString(2, especialidad);
                ps.setString(3, telefono);
                ps.setString(4, salario);
                ps.setString(5, id);
                ps.executeUpdate();
            }

            // Si cambia el plan, el vencimiento se recalcula desde la fecha de inicio
            if (rol.equals("SOCIO")) {
                sql = "UPDATE socios SET id_plan = ?, nombre_completo = ?, objetivo = ?, "
                        + "fecha_vencimiento_plan = DATE_ADD(fecha_inicio_plan, INTERVAL (SELECT duracion_dias FROM planes WHERE id_plan = ?) DAY) "
                        + "WHERE id_usuario = ?";
                ps = con.prepareStatement(sql);
                ps.setString(1, plan);
                ps.setString(2, nombre);
                ps.setString(3, objetivo);
                ps.setString(4, plan);
                ps.setString(5, id);
                ps.executeUpdate();
            }
            return resultado;

        } catch (Exception e) {
            System.out.println("Error: "+e.getMessage());
            return resultado;
        }
    }
}
