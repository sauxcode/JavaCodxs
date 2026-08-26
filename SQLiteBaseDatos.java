/**
 * Implementación de IBaseDatos usando SQLite.
 * Esta clase se encarga de realizar operaciones CRUD y consultas JOIN con la
 * base de datos SQLite.
 */
public class SQLiteBaseDatos {

    private final String url;

    /**
     * Constructor.
     * 
     * @param rutaBD Ruta del archivo SQLite, por ejemplo: "data/nomina.db".
     */
    public SQLiteBaseDatos(String rutaBD) {
        this.url = "jdbc:sqlite:" + rutaBD;
        inicializarBaseDatos();
    }

    @Override
    public Connection obtenerConexion() throws SQLException {
        return conectar();
    }

    /**
     * Si el archivo no existe, lo crea y ejecuta las migraciones iniciales.
     */
    private void inicializarBaseDatos() {
        File file = new File(url.replace("jdbc:sqlite:", ""));
        boolean nueva = !file.exists();

        try {
            // Esto crea automáticamente el archivo si no existe
            Connection conn = conectar();
            conn.close();

            if (nueva) {
                System.out.println("Creando nueva base de datos en: " + url.replace("jdbc:sqlite:", ""));

                // Ejecutar migraciones automáticas
                MigrationManager migrator = new MigrationManager((iBaseDatos) this, "src/main/resources/migrations");
                migrator.runPendingMigrations();

                System.out.println("Base de datos inicializada correctamente.");
            }
        } catch (SQLException e) {
            System.err.println("Error al inicializar la base de datos: " + e.getMessage());
        }
    }

    /**
     * Obtiene una conexión a la base de datos.
     */
    private Connection conectar() throws SQLException {
        return DriverManager.getConnection(url);
    }

    /**
     * Inserta un registro.
     */
    @Override
    public boolean insertar(String tabla, Map<String, Object> data) {
        String campos = String.join(", ", data.keySet());
        String placeholders = String.join(", ", Collections.nCopies(data.size(), "?"));
        String sql = "INSERT INTO " + tabla + " (" + campos + ") VALUES (" + placeholders + ")";

        try (Connection conn = conectar(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            int i = 1;
            for (Object valor : data.values()) {
                stmt.setObject(i++, valor);
            }
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("Error al insertar: " + e.getMessage());
            return false;
        }
    }

    /**
     * Actualiza un registro por ID.
     */
    @Override
    public boolean actualizar(String tabla, Map<String, Object> data, int id) {
        String setClause = String.join(", ", data.keySet().stream().map(k -> k + " = ?").toList());
        String sql = "UPDATE " + tabla + " SET " + setClause + " WHERE id = ?";

        try (Connection conn = conectar(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            int i = 1;
            for (Object valor : data.values()) {
                stmt.setObject(i++, valor);
            }
            stmt.setInt(i, id);
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("Error al actualizar: " + e.getMessage());
            return false;
        }
    }

    /**
     * Elimina un registro por ID.
     */
    @Override
    public boolean eliminar(String tabla, int id) {
        String sql = "DELETE FROM " + tabla + " WHERE id = ?";

        try (Connection conn = conectar(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("Error al eliminar: " + e.getMessage());
            return false;
        }
    }

    /**
     * Elimina un registro por ID.
     */
    @Override
    public boolean eliminarConCondicion(String tabla, String condicion, Object... params) {
        String sql = "DELETE FROM " + tabla + " WHERE " + condicion;

        try (Connection conn = conectar(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            for (int i = 0; i < params.length; i++) {
                stmt.setObject(i + 1, params[i]);
            }
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("Error al eliminar con condición: " + e.getMessage());
            return false;
        }
    }

    /**
     * Busca un registro por ID.
     */
    @Override
    public Map<String, Object> buscarPorId(String tabla, int id) {
        String sql = "SELECT * FROM " + tabla + " WHERE id = ?";
        try (Connection conn = conectar(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return extraerFila(rs);
            }
        } catch (SQLException e) {
            System.err.println("Error al buscar por ID: " + e.getMessage());
        }
        return null;
    }

    /**
     * Devuelve todos los registros de una tabla.
     */
    @Override
    public List<Map<String, Object>> buscarTodos(String tabla) {
        String sql = "SELECT * FROM " + tabla;
        try (Connection conn = conectar();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {
            return extraerFilas(rs);
        } catch (SQLException e) {
            System.err.println("Error al buscar todos: " + e.getMessage());
            return Collections.emptyList();
        }
    }

    /**
     * Realiza una búsqueda con WHERE dinámico.
     */
    @Override
    public List<Map<String, Object>> buscarDonde(String tabla, String condicion, Object... params) {
        String sql = "SELECT * FROM " + tabla + " WHERE " + condicion;
        try (Connection conn = conectar(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            for (int i = 0; i < params.length; i++) {
                stmt.setObject(i + 1, params[i]);
            }
            ResultSet rs = stmt.executeQuery();
            return extraerFilas(rs);
        } catch (SQLException e) {
            System.err.println("Error en buscarDonde: " + e.getMessage());
            return Collections.emptyList();
        }
    }

    /**
     * Realiza una consulta JOIN dinámica entre varias tablas.
     */
    @Override
    public List<Map<String, Object>> buscarConJoin(
            List<String> tablas,
            List<String> campos,
            List<String> joins,
            String where,
            Object... params) {
        String sql = "SELECT " + String.join(", ", campos)
                + " FROM " + String.join(", ", tablas)
                + " " + String.join(" ", joins);

        if (where != null && !where.isBlank()) {
            sql += " WHERE " + where;
        }

        try (Connection conn = conectar(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            for (int i = 0; i < params.length; i++) {
                stmt.setObject(i + 1, params[i]);
            }

            ResultSet rs = stmt.executeQuery();
            return extraerFilas(rs);

        } catch (SQLException e) {
            System.err.println("Error en buscarConJoin: " + e.getMessage());
            return Collections.emptyList();
        }
    }

    // ======================
    // MÉTODOS AUXILIARES
    // ======================

    private Map<String, Object> extraerFila(ResultSet rs) throws SQLException {
        Map<String, Object> fila = new HashMap<>();
        ResultSetMetaData meta = rs.getMetaData();
        for (int i = 1; i <= meta.getColumnCount(); i++) {
            fila.put(meta.getColumnName(i), rs.getObject(i));
        }
        return fila;
    }

    private List<Map<String, Object>> extraerFilas(ResultSet rs) throws SQLException {
        List<Map<String, Object>> lista = new ArrayList<>();
        while (rs.next()) {
            lista.add(extraerFila(rs));
        }
        return lista;
    }
}
