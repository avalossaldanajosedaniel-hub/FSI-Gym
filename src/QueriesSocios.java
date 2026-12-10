/**
 * Consultas SQL simples, de agrupamiento y sobre vistas para el módulo de Socios.
 */
public class QueriesSocios {

    // --- Consultas simples (WHERE, JOIN, parámetros) ---

    public static final String TODOS_SOCIOS_CON_FOTO =
            "SELECT id_socio, socios.id_usuario, nombre_completo, nombre_plan, objetivo, "
            + "fecha_inicio_plan, fecha_vencimiento_plan, foto\n"
            + "FROM socios\n"
            + "JOIN usuarios\n"
            + "ON socios.id_usuario = usuarios.id_usuario\n"
            + "JOIN planes\n"
            + "ON socios.id_plan = planes.id_plan\n"
            + "ORDER BY id_socio";

    public static final String BUSCAR_POR_NOMBRE =
            "SELECT id_socio, socios.id_usuario, nombre_completo, nombre_plan, objetivo, "
            + "fecha_inicio_plan, fecha_vencimiento_plan, foto\n"
            + "FROM socios\n"
            + "JOIN usuarios\n"
            + "ON socios.id_usuario = usuarios.id_usuario\n"
            + "JOIN planes\n"
            + "ON socios.id_plan = planes.id_plan\n"
            + "WHERE nombre_completo LIKE '%%%s%%'\n"
            + "ORDER BY id_socio";

    public static final String FILTRAR_POR_PLAN =
            "SELECT id_socio, socios.id_usuario, nombre_completo, nombre_plan, objetivo, "
            + "fecha_inicio_plan, fecha_vencimiento_plan, foto\n"
            + "FROM socios\n"
            + "JOIN usuarios\n"
            + "ON socios.id_usuario = usuarios.id_usuario\n"
            + "JOIN planes\n"
            + "ON socios.id_plan = planes.id_plan\n"
            + "WHERE nombre_plan = '%s'\n"
            + "ORDER BY id_socio";

    public static final String RUTINAS_DE_SOCIO =
            "SELECT id_asignacion, rutinas.id_rutina, nombre_rutina, nivel, duracion_semanas, "
            + "nombre_completo AS entrenador, fecha_asignacion, estado, imagen_referencia\n"
            + "FROM asignaciones_rutina\n"
            + "JOIN rutinas\n"
            + "ON asignaciones_rutina.id_rutina = rutinas.id_rutina\n"
            + "JOIN entrenadores\n"
            + "ON rutinas.id_entrenador = entrenadores.id_entrenador\n"
            + "WHERE id_socio = %d\n"
            + "ORDER BY fecha_asignacion DESC";

    public static final String EJERCICIOS_POR_RUTINA =
            "SELECT id_ejercicio, nombre_ejercicio, series, repeticiones, descanso_seg\n"
            + "FROM ejercicios_rutina\n"
            + "WHERE id_rutina = %d\n"
            + "ORDER BY id_ejercicio";

    public static final String PLANES_COMBO =
            "SELECT CONCAT(id_plan, ' - ', nombre_plan)\n"
            + "FROM planes\n"
            + "ORDER BY id_plan";

    public static final String NOMBRES_PLANES =
            "SELECT nombre_plan\n"
            + "FROM planes\n"
            + "ORDER BY id_plan";

    // --- Consultas con agrupamiento (GROUP BY) y cálculos ---

    public static final String SOCIOS_E_INGRESOS_POR_PLAN =
            "SELECT nombre_plan AS plan, COUNT(id_socio) AS total_socios, "
            + "IFNULL(SUM(precio), 0) AS ingresos_totales, precio AS precio_unitario\n"
            + "FROM planes\n"
            + "LEFT JOIN socios\n"
            + "ON planes.id_plan = socios.id_plan\n"
            + "GROUP BY planes.id_plan, nombre_plan, precio\n"
            + "ORDER BY total_socios DESC";

    public static final String SOCIOS_POR_MES =
            "SELECT YEAR(fecha_inicio_plan) AS anio, MONTH(fecha_inicio_plan) AS mes, "
            + "COUNT(id_socio) AS total_socios, SUM(precio) AS ingresos\n"
            + "FROM socios\n"
            + "JOIN planes\n"
            + "ON socios.id_plan = planes.id_plan\n"
            + "GROUP BY YEAR(fecha_inicio_plan), MONTH(fecha_inicio_plan)\n"
            + "ORDER BY anio, mes";

    public static final String RESUMEN_RUTINAS_POR_NIVEL =
            "SELECT nivel, COUNT(id_asignacion) AS total_asignaciones, "
            + "MIN(duracion_semanas) AS min_semanas, MAX(duracion_semanas) AS max_semanas, "
            + "ROUND(AVG(duracion_semanas), 1) AS prom_semanas\n"
            + "FROM rutinas\n"
            + "LEFT JOIN asignaciones_rutina\n"
            + "ON rutinas.id_rutina = asignaciones_rutina.id_rutina\n"
            + "GROUP BY nivel";

    public static final String ASIGNACIONES_POR_ESTADO =
            "SELECT estado, COUNT(*) AS total\n"
            + "FROM asignaciones_rutina\n"
            + "GROUP BY estado";

    // --- Consultas sobre Vistas (VIEW) ---

    public static final String VISTA_SOCIOS_PLANES =
            "SELECT *\n"
            + "FROM v_socios_planes\n"
            + "ORDER BY id_socio";

    public static final String VISTA_POR_VENCER =
            "SELECT *\n"
            + "FROM v_socios_planes\n"
            + "WHERE dias_restantes <= %d\n"
            + "ORDER BY dias_restantes ASC";

    public static final String VISTA_ASIGNACIONES_SOCIOS =
            "SELECT *\n"
            + "FROM v_asignaciones_socios\n"
            + "ORDER BY id_asignacion DESC";

    // --- Consultas exclusivas del socio autenticado (WHERE id_socio = %d) ---

    public static final String CATALOGO_PLANES =
            "SELECT id_plan, nombre_plan, duracion_dias, precio\n"
            + "FROM planes\n"
            + "ORDER BY precio";

    public static final String RUTINAS_COMBO =
            "SELECT CONCAT(id_rutina, ' - ', nombre_rutina, ' (', nivel, ')')\n"
            + "FROM rutinas\n"
            + "ORDER BY id_rutina";

    public static final String MI_PERFIL_VISTA =
            "SELECT *\n"
            + "FROM v_socios_planes\n"
            + "WHERE id_socio = %d";

    public static final String MIS_RUTINAS_VISTA =
            "SELECT id_asignacion, id_rutina, nombre_rutina, nivel, duracion_semanas, "
            + "entrenador, fecha_asignacion, estado, imagen_referencia\n"
            + "FROM v_asignaciones_socios\n"
            + "WHERE id_socio = %d\n"
            + "ORDER BY fecha_asignacion DESC";

    public static final String MIS_RUTINAS_POR_ESTADO =
            "SELECT id_asignacion, id_rutina, nombre_rutina, nivel, duracion_semanas, "
            + "entrenador, fecha_asignacion, estado, imagen_referencia\n"
            + "FROM v_asignaciones_socios\n"
            + "WHERE id_socio = %d AND estado = '%s'\n"
            + "ORDER BY fecha_asignacion DESC";

    public static final String MIS_RUTINAS_BUSCAR =
            "SELECT id_asignacion, id_rutina, nombre_rutina, nivel, duracion_semanas, "
            + "entrenador, fecha_asignacion, estado, imagen_referencia\n"
            + "FROM v_asignaciones_socios\n"
            + "WHERE id_socio = %d AND nombre_rutina LIKE '%%%s%%'\n"
            + "ORDER BY fecha_asignacion DESC";

    public static final String MIS_ESTADISTICAS_ESTADO =
            "SELECT estado, COUNT(*) AS total_rutinas\n"
            + "FROM asignaciones_rutina\n"
            + "WHERE id_socio = %d\n"
            + "GROUP BY estado";

    public static final String MIS_ESTADISTICAS_NIVEL =
            "SELECT nivel, COUNT(id_asignacion) AS total_asignaciones, "
            + "MIN(duracion_semanas) AS min_semanas, MAX(duracion_semanas) AS max_semanas, "
            + "ROUND(AVG(duracion_semanas), 1) AS prom_semanas\n"
            + "FROM asignaciones_rutina\n"
            + "JOIN rutinas\n"
            + "ON asignaciones_rutina.id_rutina = rutinas.id_rutina\n"
            + "WHERE id_socio = %d\n"
            + "GROUP BY nivel";

    public static final String MI_VOLUMEN_EJERCICIOS =
            "SELECT nombre_rutina, COUNT(id_ejercicio) AS total_ejercicios, "
            + "SUM(series) AS total_series, ROUND(AVG(descanso_seg), 0) AS descanso_prom_seg\n"
            + "FROM asignaciones_rutina\n"
            + "JOIN rutinas\n"
            + "ON asignaciones_rutina.id_rutina = rutinas.id_rutina\n"
            + "JOIN ejercicios_rutina\n"
            + "ON rutinas.id_rutina = ejercicios_rutina.id_rutina\n"
            + "WHERE id_socio = %d\n"
            + "GROUP BY rutinas.id_rutina, nombre_rutina\n"
            + "ORDER BY total_series DESC";

    public static final String MIS_RUTINAS_POR_MES =
            "SELECT YEAR(fecha_asignacion) AS anio, MONTH(fecha_asignacion) AS mes, "
            + "COUNT(id_asignacion) AS total_rutinas\n"
            + "FROM asignaciones_rutina\n"
            + "WHERE id_socio = %d\n"
            + "GROUP BY YEAR(fecha_asignacion), MONTH(fecha_asignacion)\n"
            + "ORDER BY anio, mes";
}
