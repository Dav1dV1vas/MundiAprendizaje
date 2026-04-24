package ec.edu.espoch.mundiaprendizaje.util;

public final class ValidationUtil {
    private ValidationUtil() {}

    public static String validateUsername(String username) {
        if (username == null || username.isBlank()) return "Ingresa un usuario.";
        String u = username.trim();
        if (u.length() < 3) return "El usuario debe tener al menos 3 caracteres.";
        if (!u.matches("[A-Za-z0-9._-]+")) return "Usa solo letras, números y . _ -";
        return null;
    }

    public static String validatePassword(String password) {
        if (password == null || password.isBlank()) return "Ingresa una contraseña.";
        if (password.length() < 4) return "La contraseña debe tener al menos 4 caracteres.";
        return null;
    }
}
