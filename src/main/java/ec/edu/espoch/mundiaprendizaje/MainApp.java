package ec.edu.espoch.mundiaprendizaje;

import ec.edu.espoch.mundiaprendizaje.controller.NavigationController;
import ec.edu.espoch.mundiaprendizaje.dao.Database;
import ec.edu.espoch.mundiaprendizaje.util.CssUtil;
import javafx.application.Application;
import javafx.stage.Stage;

public class MainApp extends Application {

    @Override
    public void start(Stage primaryStage) {
        Database.getInstance().init();

        CssUtil.preload();

        NavigationController nav = new NavigationController(primaryStage);
        nav.showLogin();
    }

    @Override
    public void stop() {
        Database.getInstance().shutdown();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
