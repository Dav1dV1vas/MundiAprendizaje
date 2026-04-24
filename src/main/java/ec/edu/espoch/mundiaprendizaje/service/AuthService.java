package ec.edu.espoch.mundiaprendizaje.service;

import ec.edu.espoch.mundiaprendizaje.dao.UserDao;
import ec.edu.espoch.mundiaprendizaje.model.User;
import ec.edu.espoch.mundiaprendizaje.util.HashUtil;

import java.util.Optional;

/**
 * Servicio de autenticación.
 * Política: si el usuario no existe, se crea automáticamente.
 */
public final class AuthService {
    private final UserDao userDao = new UserDao();

    public LoginResult loginOrRegister(String username, String password) {
        String hash = HashUtil.sha256(password);

        Optional<UserDao.UserRecord> recOpt = userDao.findRecordByUsername(username);
        if (recOpt.isEmpty()) {
            User created = userDao.createUser(username, hash);
            return new LoginResult(created, true, "Usuario creado. Bienvenido/a.");
        }

        UserDao.UserRecord rec = recOpt.get();
        if (!rec.passwordHash().equals(hash)) {
            return new LoginResult(null, false, "Contraseña incorrecta. Intenta nuevamente.");
        }

        return new LoginResult(new User(rec.id(), rec.username()), true, "Bienvenido/a de nuevo.");
    }

    public record LoginResult(User user, boolean ok, String message) {}
}
