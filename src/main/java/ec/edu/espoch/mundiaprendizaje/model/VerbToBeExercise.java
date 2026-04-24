package ec.edu.espoch.mundiaprendizaje.model;

import java.util.List;

/** Ejercicio de inglés básico (opción múltiple). */
public final class VerbToBeExercise extends Exercise {
    private final List<String> options;
    private final String correct;

    public VerbToBeExercise(String promptEs, String promptEn, List<String> options, String correct) {
        super(Topic.VERB_TO_BE, promptEs, promptEn, 80);
        this.options = List.copyOf(options);
        this.correct = correct;
    }

    @Override
    public List<String> choices() {
        return options;
    }

    @Override
    public boolean checkAnswer(String answerRaw) {
        return correct.equalsIgnoreCase(answerRaw.trim());
    }

    @Override
    public String correctAnswerHint(Language lang) {
        return (lang == Language.EN ? "Correct answer: " : "Respuesta correcta: ") + correct;
    }

    public static VerbToBeExercise generate(int seed) {
        int i = (int)(Math.random() * 6);
        return switch (i) {
            case 0 -> new VerbToBeExercise(
                    "Completa: Yo ____ estudiante.",
                    "Complete: I ____ a student.",
                    List.of("am", "is", "are"), "am");
            case 1 -> new VerbToBeExercise(
                    "Completa: Ella ____ mi amiga.",
                    "Complete: She ____ my friend.",
                    List.of("am", "is", "are"), "is");
            case 2 -> new VerbToBeExercise(
                    "Completa: Nosotros ____ listos.",
                    "Complete: We ____ ready.",
                    List.of("am", "is", "are"), "are");
            case 3 -> new VerbToBeExercise(
                    "Completa: Ellos ____ en clase.",
                    "Complete: They ____ in class.",
                    List.of("am", "is", "are"), "are");
            case 4 -> new VerbToBeExercise(
                    "Completa: Tú ____ mi compañero.",
                    "Complete: You ____ my classmate.",
                    List.of("am", "is", "are"), "are");
            default -> new VerbToBeExercise(
                    "Completa: El profesor ____ aquí.",
                    "Complete: The teacher ____ here.",
                    List.of("am", "is", "are"), "is");
        };
    }
}
