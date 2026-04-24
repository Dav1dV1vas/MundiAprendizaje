package ec.edu.espoch.mundiaprendizaje.util;

import ec.edu.espoch.mundiaprendizaje.config.AppConfig;

/** Utilidad de estilos CSS. */
public final class CssUtil {
    private CssUtil() {}

    private static final String MAIN_CSS = "/styles/app.css";

    public static void preload() {
        // No-op. Mantiene el punto de entrada para futuras mejoras.
    }

    public static String mainStylesheet() {
        return CssUtil.class.getResource(MAIN_CSS).toExternalForm();
    }

    public static String appTitle(String extra) {
        if (extra == null || extra.isBlank()) return AppConfig.APP_NAME;
        return AppConfig.APP_NAME + " — " + extra;
    }
}
