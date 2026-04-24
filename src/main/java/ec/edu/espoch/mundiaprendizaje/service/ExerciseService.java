package ec.edu.espoch.mundiaprendizaje.service;

import ec.edu.espoch.mundiaprendizaje.model.Exercise;
import ec.edu.espoch.mundiaprendizaje.model.LinearEquationExercise;
import ec.edu.espoch.mundiaprendizaje.model.QuadraticEquationExercise;
import ec.edu.espoch.mundiaprendizaje.model.Topic;
import ec.edu.espoch.mundiaprendizaje.model.VerbToBeExercise;

/** Genera ejercicios aleatorios por tema. */
public final class ExerciseService {

    public Exercise nextExercise(Topic topic) {
        int seed = (int)(System.nanoTime() & 0x7fffffff);
        return switch (topic) {
            case LINEAR_EQUATIONS -> LinearEquationExercise.generate(seed);
            case QUADRATIC_EQUATIONS -> QuadraticEquationExercise.generate(seed);
            case VERB_TO_BE -> VerbToBeExercise.generate(seed);
        };
    }
}
