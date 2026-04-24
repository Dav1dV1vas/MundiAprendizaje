package ec.edu.espoch.mundiaprendizaje.model;

public record Result(
        int id,
        int userId,
        Topic topic,
        boolean correct,
        int points,
        String details,
        String createdAt
) {}
