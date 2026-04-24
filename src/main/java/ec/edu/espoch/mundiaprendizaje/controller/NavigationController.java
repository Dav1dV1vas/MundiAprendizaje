package ec.edu.espoch.mundiaprendizaje.controller;

import ec.edu.espoch.mundiaprendizaje.model.Language;
import ec.edu.espoch.mundiaprendizaje.model.Topic;
import ec.edu.espoch.mundiaprendizaje.model.User;
import ec.edu.espoch.mundiaprendizaje.service.AuthService;
import ec.edu.espoch.mundiaprendizaje.service.ExerciseService;
import ec.edu.espoch.mundiaprendizaje.service.ResultService;
import ec.edu.espoch.mundiaprendizaje.util.CssUtil;
import ec.edu.espoch.mundiaprendizaje.util.DialogUtil;
import ec.edu.espoch.mundiaprendizaje.view.DashboardView;
import ec.edu.espoch.mundiaprendizaje.view.ExerciseView;
import ec.edu.espoch.mundiaprendizaje.view.LoginView;
import ec.edu.espoch.mundiaprendizaje.view.ResultsView;
import javafx.scene.Scene;
import javafx.stage.Stage;

/** Controlador de navegación (orquesta pantallas). */
public final class NavigationController {
    private final Stage stage;

    private final AuthService authService = new AuthService();
    private final ExerciseService exerciseService = new ExerciseService();
    private final ResultService resultService = new ResultService();

    private User currentUser;
    private Language language = Language.ES;

    public NavigationController(Stage stage) {
        this.stage = stage;
        this.stage.setMinWidth(960);
        this.stage.setMinHeight(640);
    }

    public void showLogin() {
        LoginView view = new LoginView();
        new LoginController(this, view, authService).wire();

        Scene scene = new Scene(view.getRoot(), 1120, 720);
        scene.getStylesheets().add(CssUtil.mainStylesheet());
        stage.setTitle(CssUtil.appTitle("Login"));
        stage.setScene(scene);
        stage.show();
    }

    public void showDashboard() {
        if (currentUser == null) { showLogin(); return; }

        DashboardView view = new DashboardView();
        new DashboardController(this, view, resultService).wire();

        Scene scene = new Scene(view.getRoot(), 1120, 720);
        scene.getStylesheets().add(CssUtil.mainStylesheet());
        stage.setTitle(CssUtil.appTitle("Dashboard"));
        stage.setScene(scene);
        stage.show();
    }

    public void showExercise(Mode mode, Topic topic) {
        if (currentUser == null) { showLogin(); return; }

        ExerciseView view = new ExerciseView();
        new ExerciseController(this, view, exerciseService, resultService, mode, topic).wire();

        Scene scene = new Scene(view.getRoot(), 1120, 720);
        scene.getStylesheets().add(CssUtil.mainStylesheet());
        stage.setTitle(CssUtil.appTitle(mode == Mode.GAME ? "Reto" : "Practica"));
        stage.setScene(scene);
        stage.show();
    }

    public void showResults() {
        if (currentUser == null) { showLogin(); return; }

        ResultsView view = new ResultsView();
        new ResultsController(this, view, resultService).wire();

        Scene scene = new Scene(view.getRoot(), 1120, 720);
        scene.getStylesheets().add(CssUtil.mainStylesheet());
        stage.setTitle(CssUtil.appTitle("Resultados"));
        stage.setScene(scene);
        stage.show();
    }

    public void showHelp() {
        String msg =
                "MundiAprendizaje - Ayuda rapida\n\n" +
                "• Practica: responde sin presion, aprende con feedback inmediato.\n" +
                "• Reto: responde rapido y acumula puntos.\n\n" +
                "Consejos:\n" +
                "- Usa coma o punto en decimales.\n" +
                "- En ecuaciones cuadraticas: escribe dos raices, ejemplo: 2,-3\n\n" +
                "Usabilidad (Nielsen) aplicada:\n" +
                "- Estado visible, consistencia, prevencion de errores, control del usuario y mensajes claros.";
        DialogUtil.info("Ayuda", msg);
    }

    public void logout() {
        currentUser = null;
        showLogin();
    }

    public void setCurrentUser(User u) { this.currentUser = u; }
    public User currentUser() { return currentUser; }

    public Language language() { return language; }
    public void setLanguage(Language lang) { this.language = lang; }
}
