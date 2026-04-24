package ec.edu.espoch.mundiaprendizaje.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Text;

public final class DashboardView implements BaseView {
    private final BorderPane root = new BorderPane();

    // Navegación
    private final Button dashboardBtn = new Button("Dashboard");
    private final Button practiceBtn = new Button("Practicar");
    private final Button playBtn = new Button("Jugar");
    private final Button resultsBtn = new Button("Resultados");
    private final Button helpBtn = new Button("Ayuda");
    private final Button logoutBtn = new Button("Cerrar sesión");

    // Contenido
    private final Label welcomeLabel = new Label();
    private final Label statsLabel = new Label();
    private final ComboBox<String> topicCombo = new ComboBox<>();
    private final Button startPracticeBtn = new Button("Iniciar práctica");
    private final Button startGameBtn = new Button("Iniciar reto");
    private final ToggleButton langToggle = new ToggleButton("ES");

    public DashboardView() {
        root.getStyleClass().add("root");
        root.setPadding(new Insets(14));

        root.setLeft(buildSidebar());
        root.setTop(buildTopbar());
        root.setCenter(buildCenter());
    }

    private Parent buildSidebar() {
        VBox side = new VBox(10);
        side.getStyleClass().add("sidebar");
        side.setPadding(new Insets(14));
        side.setMinWidth(220);

        Text logo = new Text("MA");
        logo.getStyleClass().add("logo");

        Label app = new Label("MundiAprendizaje");
        app.getStyleClass().add("h2");

        VBox nav = new VBox(8, dashboardBtn, practiceBtn, playBtn, resultsBtn, helpBtn);
        nav.getStyleClass().add("nav");

        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);

        logoutBtn.getStyleClass().add("danger");

        side.getChildren().addAll(logo, app, new Separator(), nav, spacer, logoutBtn);
        return side;
    }

    private Parent buildTopbar() {
        HBox top = new HBox(12);
        top.getStyleClass().add("topbar");
        top.setPadding(new Insets(10, 12, 10, 12));
        top.setAlignment(Pos.CENTER_LEFT);

        welcomeLabel.getStyleClass().add("h2");
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        langToggle.getStyleClass().add("chip");
        top.getChildren().addAll(welcomeLabel, spacer, new Label("Idioma:"), langToggle);
        return top;
    }

    private Parent buildCenter() {
        VBox center = new VBox(12);
        center.setPadding(new Insets(14, 0, 0, 14));

        HBox cards = new HBox(12, buildStartCard(), buildStatsCard());
        cards.setAlignment(Pos.TOP_LEFT);

        center.getChildren().addAll(cards);
        return center;
    }

    private Parent buildStartCard() {
        VBox card = new VBox(10);
        card.getStyleClass().add("panel");
        card.setPadding(new Insets(16));
        card.setMinWidth(520);

        Label title = new Label("Empezar");
        title.getStyleClass().add("h2");

        Label hint = new Label("Elige un tema y comienza. Práctica = sin presión. Reto = con puntos.");
        hint.getStyleClass().add("muted");
        hint.setWrapText(true);

        topicCombo.getItems().addAll(
                "Ecuaciones de 1er grado",
                "Ecuaciones de 2do grado",
                "Verbo To Be"
        );
        topicCombo.getSelectionModel().select(0);

        HBox actions = new HBox(10, startPracticeBtn, startGameBtn);
        startPracticeBtn.getStyleClass().add("primary");
        startGameBtn.getStyleClass().add("secondary");

        card.getChildren().addAll(title, hint, new Label("Tema"), topicCombo, actions);
        return card;
    }

    private Parent buildStatsCard() {
        VBox card = new VBox(10);
        card.getStyleClass().add("panel");
        card.setPadding(new Insets(16));
        card.setMinWidth(300);

        Label title = new Label("Tu progreso");
        title.getStyleClass().add("h2");

        statsLabel.getStyleClass().add("status");
        statsLabel.setWrapText(true);

        card.getChildren().addAll(title, statsLabel);
        return card;
    }

    @Override
    public Parent getRoot() {
        return root;
    }

    public Button dashboardBtn() { return dashboardBtn; }
    public Button practiceBtn() { return practiceBtn; }
    public Button playBtn() { return playBtn; }
    public Button resultsBtn() { return resultsBtn; }
    public Button helpBtn() { return helpBtn; }
    public Button logoutBtn() { return logoutBtn; }

    public Label welcomeLabel() { return welcomeLabel; }
    public Label statsLabel() { return statsLabel; }
    public ComboBox<String> topicCombo() { return topicCombo; }
    public Button startPracticeBtn() { return startPracticeBtn; }
    public Button startGameBtn() { return startGameBtn; }
    public ToggleButton langToggle() { return langToggle; }
}
