package ec.edu.espoch.mundiaprendizaje.model;

import java.util.Collections;
import java.util.List;

/**
 * Abstracción principal de una actividad evaluable.
 * Demuestra: abstracción + polimorfismo (checkAnswer / correctAnswerHint).
 */
public abstract class Exercise {
    private final Topic topic;
    private final String promptEs;
    private final String promptEn;
    private final int points;

    protected Exercise(Topic topic, String promptEs, String promptEn, int points) {
        this.topic = topic;
        this.promptEs = promptEs;
        this.promptEn = promptEn;
        this.points = points;
    }

    // Encapsulación: atributos privados + getters (solo lectura)
    public Topic getTopic() { return topic; }
    public int getPoints() { return points; }

    public String prompt(Language lang) {
        return (lang == Language.EN ? promptEn : promptEs);
    }

    /** Si el ejercicio es de opción múltiple, devuelve sus opciones. */
    public List<String> choices() {
        return Collections.emptyList();
    }

    public boolean isMultipleChoice() {
        return !choices().isEmpty();
    }

    /** Evalúa la respuesta (polimorfismo). */
    public abstract boolean checkAnswer(String answerRaw);

    /** Sugerencia/solución para feedback (polimorfismo). */
    public abstract String correctAnswerHint(Language lang);
}
