package ec.edu.espoch.mundiaprendizaje.controller;

import ec.edu.espoch.mundiaprendizaje.service.ResultService;
import ec.edu.espoch.mundiaprendizaje.view.ResultsView;

public final class ResultsController {
    private final NavigationController nav;
    private final ResultsView view;
    private final ResultService resultService;

    public ResultsController(NavigationController nav, ResultsView view, ResultService resultService) {
        this.nav = nav;
        this.view = view;
        this.resultService = resultService;
    }

    public void wire() {
        view.backBtn().setOnAction(e -> nav.showDashboard());
        view.helpBtn().setOnAction(e -> nav.showHelp());

        var rows = resultService.recent(nav.currentUser().getId(), 30);
        view.setResults(rows);
    }
}
