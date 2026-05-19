package datos;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import modelo1.Carrera;
import modelo2.Escuela;

public class ConexionBD {

    private static final String URL = "jdbc:sqlite:uasd_carrera.db";
    private Connection conexion;

    // Establecer conexión
    public Connection conectar() throws SQLException {
        try {
            Class.forName("org.sqlite.JDBC");
            conexion = DriverManager.getConnection(URL);
            System.out.println("Conexión exitosa a SQLite");
            return conexion;

        } catch (ClassNotFoundException e) {

            System.err.println("Error: Driver JDBC de SQLite no encontrado");
            System.err.println("Debes agregar sqlite-jdbc-3.53.1.0.jar en la carpeta lib");

            throw new SQLException("Driver no encontrado", e);
        }
    }

    // Cerrar conexión
    public void cerrarConexion() {

        if (conexion != null) {

            try {

                conexion.close();
                System.out.println("Conexión cerrada");

            } catch (SQLException e) {

                System.err.println("Error al cerrar conexión: " + e.getMessage());
            }
        }
    }

    // Obtener escuelas
    public List<Escuela> obtenerEscuelas() {

        List<Escuela> escuelas = new ArrayList<>();

        String sql = "SELECT id, nombre FROM escuelas ORDER BY nombre";

        try (Connection conn = conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {

                Escuela escuela = new Escuela();

                escuela.setId(rs.getInt("id"));
                escuela.setNombre(rs.getString("nombre"));

                escuelas.add(escuela);
            }

        } catch (SQLException e) {

            System.err.println("Error al obtener escuelas: " + e.getMessage());
        }

        return escuelas;
    }

    // Obtener carreras por escuela
public List<Carrera> obtenerCarrerasPorEscuela(int escuelaId) {

    List<Carrera> carreras = new ArrayList<>();

    String sql =
            "SELECT c.id, c.nombre, c.duracion_semestres, " +
            "c.creditos_totales, c.descripcion, c.link_pensum, " +
            "e.nombre AS escuela_nombre " +
            "FROM carreras c " +
            "JOIN escuelas e ON c.id_escuela = e.id " +
            "WHERE c.id_escuela = ? " +
            "ORDER BY c.nombre";

    try (Connection conn = conectar();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {

        pstmt.setInt(1, escuelaId);

        try (ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {

                Carrera carrera = new Carrera();

                carrera.setId(rs.getInt("id"));
                carrera.setNombre(rs.getString("nombre"));
                carrera.setDuracionSemestres(rs.getInt("duracion_semestres"));
                carrera.setCreditosTotales(rs.getInt("creditos_totales"));
                carrera.setDescripcion(rs.getString("descripcion"));
                carrera.setLinkPensum(rs.getString("link_pensum"));
                carrera.setNombreEscuela(rs.getString("escuela_nombre"));

                carreras.add(carrera);
            }
        }

    } catch (SQLException e) {

        System.err.println("Error al obtener carreras: " + e.getMessage());
    }

    return carreras;
}

    // Probar conexión
    public boolean probarConexion() {

        try (Connection conn = conectar()) {

            System.out.println("Conexión exitosa a SQLite - Base de datos: uasd_carrera.db");

            return true;

        } catch (SQLException e) {

            System.err.println("Error de conexión: " + e.getMessage());

            return false;
        }
    }
}