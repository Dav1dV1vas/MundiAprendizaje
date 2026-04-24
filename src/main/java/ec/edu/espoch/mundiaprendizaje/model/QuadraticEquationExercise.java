package ec.edu.espoch.mundiaprendizaje.model;

import java.util.Arrays;

/** Ecuaciones de segundo grado con raíces enteras para facilidad de evaluación. */
public final class QuadraticEquationExercise extends Exercise {
    private final int a;
    private final int b;
    private final int c;
    private final int r1;
    private final int r2;

    public QuadraticEquationExercise(int a, int b, int c, int r1, int r2) {
        super(Topic.QUADRATIC_EQUATIONS,
                "Resuelve: " + a + "x² + " + b + "x + " + c + " = 0. Ingresa raíces (r1,r2):",
                "Solve: " + a + "x² + " + b + "x + " + c + " = 0. Enter roots (r1,r2):",
                150);
        this.a = a;
        this.b = b;
        this.c = c;
        this.r1 = r1;
        this.r2 = r2;
    }

    @Override
    public boolean checkAnswer(String answerRaw) {
        try {
            String s = answerRaw.trim().replace(";", ",").replace(" ", ",");
            String[] parts = s.split(",");
            int[] got = Arrays.stream(parts)
                    .filter(p -> !p.isBlank())
                    .map(String::trim)
                    .mapToInt(Integer::parseInt)
                    .toArray();
            if (got.length != 2) return false;
            // sin importar el orden
            return (got[0] == r1 && got[1] == r2) || (got[0] == r2 && got[1] == r1);
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public String correctAnswerHint(Language lang) {
        return (lang == Language.EN ? "Roots: " : "Raíces: ") + r1 + ", " + r2;
    }

    public static QuadraticEquationExercise generate(int seed) {
        int r1 = -5 + (int)(Math.random() * 11);
        int r2 = -5 + (int)(Math.random() * 11);
        if (r1 == r2) r2 = r1 + 1;
        int a = 1; // simple
        int b = -a * (r1 + r2);
        int c = a * r1 * r2;
        return new QuadraticEquationExercise(a, b, c, r1, r2);
    }
}
