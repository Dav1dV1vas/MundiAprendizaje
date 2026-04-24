package ec.edu.espoch.mundiaprendizaje.dao;

import ec.edu.espoch.mundiaprendizaje.config.AppConfig;

import java.nio.file.Files;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

/** Singleton para gestionar la conexión a SQLite y crear el esquema. */
public final class Database {
    private static final Database INSTANCE = new Database();
    private Connection connection;

    private Database() {}

    public static Database getInstance() {
        return INSTANCE;
    }

    public synchronized Connection getConnection() {
        if (connection == null) throw new IllegalStateException("BD no inicializada");
        return connection;
    }

    public synchronized void init() {
        try {
            Files.createDirectories(AppConfig.DATA_DIR);
            String url = "jdbc:sqlite:" + AppConfig.DB_PATH.toString();
            connection = DriverManager.getConnection(url);

            String createUsers =
                    "CREATE TABLE IF NOT EXISTS users (" +
                    "  id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "  username TEXT NOT NULL UNIQUE," +
                    "  password_hash TEXT NOT NULL," +
                    "  created_at TEXT NOT NULL" +
                    ");";

            String createResults =
                    "CREATE TABLE IF NOT EXISTS results (" +
                    "  id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "  user_id INTEGER NOT NULL," +
                    "  topic TEXT NOT NULL," +
                    "  correct INTEGER NOT NULL," +
                    "  points INTEGER NOT NULL," +
                    "  details TEXT," +
                    "  created_at TEXT NOT NULL," +
                    "  FOREIGN KEY (user_id) REFERENCES users(id)" +
                    ");";

            try (Statement st = connection.createStatement()) {
                st.executeUpdate(createUsers);
                st.executeUpdate(createResults);
            }
        } catch (Exception e) {
            throw new IllegalStateException("No se pudo inicializar la base de datos", e);
        }
    }

    public synchronized void shutdown() {
        try {
            if (connection != null) connection.close();
        } catch (Exception ignored) {
        } finally {
            connection = null;
        }
    }
}
