package ec.edu.espoch.mundiaprendizaje.config;

import java.nio.file.Path;
import java.nio.file.Paths;

public final class AppConfig {
    private AppConfig() {}

    public static final String APP_NAME = "MundiAprendizaje";
    public static final String APP_VERSION = "1.0.0";

    // Directorio de datos (en el home del usuario) para que el ZIP sea portable.
    public static final Path DATA_DIR =
            Paths.get(System.getProperty("user.home"), ".mundiaprendizaje");
    public static final Path DB_PATH = DATA_DIR.resolve("mundiaprendizaje.db");

    public static final double DEFAULT_WIDTH = 1120;
    public static final double DEFAULT_HEIGHT = 720;
}
