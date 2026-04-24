package ec.edu.espoch.mundiaprendizaje.dao;

import ec.edu.espoch.mundiaprendizaje.model.Result;
import ec.edu.espoch.mundiaprendizaje.model.Topic;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public final class ResultDao {

    public void insert(Result r) {
        String sql = "INSERT INTO results(user_id, topic, correct, points, details, created_at) VALUES(?,?,?,?,?,?)";
        try (PreparedStatement ps = Database.getInstance().getConnection().prepareStatement(sql)) {
            ps.setInt(1, r.userId());
            ps.setString(2, r.topic().name());
            ps.setInt(3, r.correct() ? 1 : 0);
            ps.setInt(4, r.points());
            ps.setString(5, r.details());
            ps.setString(6, r.createdAt());
            ps.executeUpdate();
        } catch (Exception e) {
            throw new IllegalStateException("Error guardando resultado", e);
        }
    }

    public List<Result> recentForUser(int userId, int limit) {
        String sql = "SELECT id, user_id, topic, correct, points, details, created_at " +
                     "FROM results WHERE user_id = ? ORDER BY id DESC LIMIT ?";
        List<Result> out = new ArrayList<>();
        try (PreparedStatement ps = Database.getInstance().getConnection().prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.setInt(2, limit);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    out.add(new Result(
                            rs.getInt("id"),
                            rs.getInt("user_id"),
                            Topic.valueOf(rs.getString("topic")),
                            rs.getInt("correct") == 1,
                            rs.getInt("points"),
                            rs.getString("details"),
                            rs.getString("created_at")
                    ));
                }
            }
            return out;
        } catch (Exception e) {
            throw new IllegalStateException("Error consultando resultados", e);
        }
    }

    public Stats statsForUser(int userId) {
        String sql = "SELECT COUNT(*) as total, COALESCE(SUM(correct),0) as corrects, COALESCE(SUM(points),0) as points FROM results WHERE user_id = ?";
        try (PreparedStatement ps = Database.getInstance().getConnection().prepareStatement(sql)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                int total = rs.getInt("total");
                int corrects = rs.getInt("corrects");
                int points = rs.getInt("points");
                return new Stats(total, corrects, points);
            }
        } catch (Exception e) {
            throw new IllegalStateException("Error consultando estadísticas", e);
        }
    }

    public record Stats(int totalAnswered, int correctAnswered, int totalPoints) {
        public int accuracyPercent() {
            if (totalAnswered <= 0) return 0;
            return Math.round((correctAnswered * 100f) / totalAnswered);
        }
    }
}
