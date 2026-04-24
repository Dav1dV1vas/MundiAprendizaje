package ec.edu.espoch.mundiaprendizaje.controller;

import ec.edu.espoch.mundiaprendizaje.model.Language;
import ec.edu.espoch.mundiaprendizaje.model.Topic;
import ec.edu.espoch.mundiaprendizaje.service.ResultService;
import ec.edu.espoch.mundiaprendizaje.view.DashboardView;

public final class DashboardController {
    private final NavigationController nav;
    private final DashboardView view;
    private final ResultService resultService;

    public DashboardController(NavigationController nav, DashboardView view, ResultService resultService) {
        this.nav = nav;
        this.view = view;
        this.resultService = resultService;
    }

    public void wire() {
        var user = nav.currentUser();
        view.welcomeLabel().setText("Hola, " + user.getUsername());
        refreshStats();

        view.langToggle().setSelected(nav.language() == Language.EN);
        updateLangChip();
        view.langToggle().setOnAction(e -> {
            nav.setLanguage(view.langToggle().isSelected() ? Language.EN : Language.ES);
            updateLangChip();
            refreshStats();
        });

        view.helpBtn().setOnAction(e -> nav.showHelp());
        view.logoutBtn().setOnAction(e -> nav.logout());
        view.resultsBtn().setOnAction(e -> nav.showResults());

        view.startPracticeBtn().setOnAction(e -> nav.showExercise(Mode.PRACTICE, selectedTopic()));
        view.startGameBtn().setOnAction(e -> nav.showExercise(Mode.GAME, selectedTopic()));

        view.practiceBtn().setOnAction(e -> nav.showExercise(Mode.PRACTICE, selectedTopic()));
        view.playBtn().setOnAction(e -> nav.showExercise(Mode.GAME, selectedTopic()));
        view.dashboardBtn().setOnAction(e -> nav.showDashboard());
    }

    private void updateLangChip() {
        view.langToggle().setText(nav.language() == Language.EN ? "EN" : "ES");
    }

    private Topic selectedTopic() {
        int idx = view.topicCombo().getSelectionModel().getSelectedIndex();
        return switch (idx) {
            case 0 -> Topic.LINEAR_EQUATIONS;
            case 1 -> Topic.QUADRATIC_EQUATIONS;
            default -> Topic.VERB_TO_BE;
        };
    }

    private void refreshStats() {
        var stats = resultService.stats(nav.currentUser().getId());
        String text = "Respuestas: " + stats.totalAnswered()
                + "\nCorrectas: " + stats.correctAnswered()
                + "\nPrecision: " + stats.accuracyPercent() + "%"
                + "\nPuntos: " + stats.totalPoints();
        view.statsLabel().setText(text);
    }
}
