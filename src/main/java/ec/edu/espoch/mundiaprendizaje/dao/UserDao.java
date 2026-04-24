package ec.edu.espoch.mundiaprendizaje.dao;

import ec.edu.espoch.mundiaprendizaje.model.User;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.Instant;
import java.util.Optional;

public final class UserDao {

    public Optional<UserRecord> findRecordByUsername(String username) {
        String sql = "SELECT id, username, password_hash FROM users WHERE username = ?";
        try (PreparedStatement ps = Database.getInstance().getConnection().prepareStatement(sql)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) return Optional.empty();
                return Optional.of(new UserRecord(
                        rs.getInt("id"),
                        rs.getString("username"),
                        rs.getString("password_hash")
                ));
            }
        } catch (Exception e) {
            throw new IllegalStateException("Error consultando usuario", e);
        }
    }

    public User createUser(String username, String passwordHash) {
        String sql = "INSERT INTO users(username, password_hash, created_at) VALUES(?,?,?)";
        try (PreparedStatement ps = Database.getInstance().getConnection()
                .prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, username);
            ps.setString(2, passwordHash);
            ps.setString(3, Instant.now().toString());
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (!keys.next()) throw new IllegalStateException("No se generó id");
                int id = keys.getInt(1);
                return new User(id, username);
            }
        } catch (Exception e) {
            throw new IllegalStateException("Error creando usuario", e);
        }
    }

    public record UserRecord(int id, String username, String passwordHash) {}
}
