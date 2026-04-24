package ec.edu.espoch.mundiaprendizaje.model;

public enum Topic {
    LINEAR_EQUATIONS("Ecuaciones 1er grado", "Linear equations"),
    QUADRATIC_EQUATIONS("Ecuaciones 2do grado", "Quadratic equations"),
    VERB_TO_BE("Verbo To Be", "Verb To Be");

    private final String labelEs;
    private final String labelEn;

    Topic(String labelEs, String labelEn) {
        this.labelEs = labelEs;
        this.labelEn = labelEn;
    }

    public String label(Language lang) {
        return lang == Language.EN ? labelEn : labelEs;
    }
}
