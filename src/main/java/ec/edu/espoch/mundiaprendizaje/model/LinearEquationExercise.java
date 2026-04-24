package ec.edu.espoch.mundiaprendizaje.model;

import java.text.DecimalFormat;

/** Herencia: Exercise -> LinearEquationExercise. */
public final class LinearEquationExercise extends Exercise {
    private final int a;
    private final int b;
    private final int c;
    private final double x;

    public LinearEquationExercise(int a, int b, int c, double x) {
        super(Topic.LINEAR_EQUATIONS,
                "Resuelve: " + a + "x + " + b + " = " + c + ". Ingresa x:",
                "Solve: " + a + "x + " + b + " = " + c + ". Enter x:",
                100);
        this.a = a;
        this.b = b;
        this.c = c;
        this.x = x;
    }

    @Override
    public boolean checkAnswer(String answerRaw) {
        try {
            double v = Double.parseDouble(answerRaw.trim().replace(",", "."));
            return Math.abs(v - x) <= 1e-6;
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public String correctAnswerHint(Language lang) {
        DecimalFormat df = new DecimalFormat("#.####");
        return (lang == Language.EN ? "Correct x = " : "Correcto x = ") + df.format(x);
    }

    public static LinearEquationExercise generate(int seed) {
        // seed permite reproducibilidad ligera si se desea.
        int a = 1 + (int)(Math.random() * 9);
        int xInt = -5 + (int)(Math.random() * 11);
        int b = -10 + (int)(Math.random() * 21);
        int c = a * xInt + b;
        return new LinearEquationExercise(a, b, c, xInt);
    }
}
