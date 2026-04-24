package ec.edu.espoch.mundiaprendizaje.controller;

import ec.edu.espoch.mundiaprendizaje.model.Exercise;
import ec.edu.espoch.mundiaprendizaje.model.Language;
import ec.edu.espoch.mundiaprendizaje.model.Topic;
import ec.edu.espoch.mundiaprendizaje.service.ExerciseService;
import ec.edu.espoch.mundiaprendizaje.service.ResultService;
import ec.edu.espoch.mundiaprendizaje.view.ExerciseView;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;

public final class ExerciseController {
    private final NavigationController nav;
    private final ExerciseView view;
    private final ExerciseService exerciseService;
    private final ResultService resultService;
    private final Mode mode;
    private final Topic topic;

    private Exercise current;
    private boolean lastAnswered = false;

    private Timeline timer;
    private int secondsLeft = 60;

    public ExerciseController(NavigationController nav,
                              ExerciseView view,
                              ExerciseService exerciseService,
                              ResultService resultService,
                              Mode mode,
                              Topic topic) {
        this.nav = nav;
        this.view = view;
        this.exerciseService = exerciseService;
        this.resultService = resultService;
        this.mode = mode;
        this.topic = topic;
    }

    public void wire() {
        view.langToggle().setSelected(nav.language() == Language.EN);
        updateLangChip();

        view.langToggle().setOnAction(e -> {
            nav.setLanguage(view.langToggle().isSelected() ? Language.EN : Language.ES);
            updateLangChip();
            renderExercise();
        });

        view.backBtn().setOnAction(e -> {
            stopTimer();
            nav.showDashboard();
        });

        view.helpBtn().setOnAction(e -> nav.showHelp());

        view.submitBtn().setOnAction(e -> submit());
        view.nextBtn().setOnAction(e -> next());

        start();
    }

    private void start() {
        next();
        if (mode == Mode.GAME) startTimer();
    }

    private void startTimer() {
        secondsLeft = 60;
        timer = new Timeline(new KeyFrame(Duration.seconds(1), e -> {
            secondsLeft--;
            updateTitle();
            if (secondsLeft <= 0) {
                stopTimer();
                view.feedbackLabel().setText("Tiempo terminado. Volviendo al dashboard...");
                new Timeline(new KeyFrame(Duration.millis(900), ev -> nav.showDashboard())).play();
            }
        }));
        timer.setCycleCount(Timeline.INDEFINITE);
        timer.play();
        updateTitle();
    }

    private void stopTimer() {
        if (timer != null) timer.stop();
        timer = null;
    }

    private void updateTitle() {
        String base = topicLabel();
        if (mode == Mode.GAME) base = base + " - Reto (" + secondsLeft + "s)";
        else base = base + " - Practica";
        view.titleLabel().setText(base);
    }

    private String topicLabel() {
        return switch (topic) {
            case LINEAR_EQUATIONS -> "Ecuaciones 1er grado";
            case QUADRATIC_EQUATIONS -> "Ecuaciones 2do grado";
            case VERB_TO_BE -> "Verb To Be";
        };
    }

    private void updateLangChip() {
        view.langToggle().setText(nav.language() == Language.EN ? "EN" : "ES");
    }

    private void renderExercise() {
        if (current == null) return;
        updateTitle();
        view.promptText().setText(current.prompt(nav.language()));

        if (current.isMultipleChoice()) {
            String[] opts = current.choices().toArray(String[]::new);
            view.showMultipleChoice(opts);
        } else {
            view.showFreeText();
            view.answerField().clear();
        }

        view.feedbackLabel().setText("");
        lastAnswered = false;
    }

    private void next() {
        current = exerciseService.nextExercise(topic);
        renderExercise();
    }

    private void submit() {
        if (current == null) return;

        String ans = readAnswer();
        if (ans == null || ans.isBlank()) {
            view.feedbackLabel().setText("Ingresa una respuesta antes de enviar.");
            return;
        }

        boolean ok = current.checkAnswer(ans);
        int basePoints = current.getPoints();
        int gained = ok ? basePoints : 0;
        if (mode == Mode.GAME && ok) gained = (int)Math.round(basePoints * 1.2);

        String feedback = ok ? "Correcto! +" + gained + " pts" :
                "Incorrecto. " + current.correctAnswerHint(nav.language());
        view.feedbackLabel().setText(feedback);

        if (!lastAnswered) {
            resultService.save(nav.currentUser().getId(), current.getTopic(), ok, gained,
                    current.prompt(Language.ES));
            lastAnswered = true;
        }
    }

    private String readAnswer() {
        if (current.isMultipleChoice()) {
            var t = view.optionsGroup().getSelectedToggle();
            if (t == null) return "";
            return ((javafx.scene.control.RadioButton)t).getText();
        }
        return view.answerField().getText();
    }
}
