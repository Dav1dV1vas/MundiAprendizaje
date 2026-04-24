package ec.edu.espoch.mundiaprendizaje.view;

import ec.edu.espoch.mundiaprendizaje.config.AppConfig;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Text;

public final class LoginView implements BaseView {
    private final BorderPane root = new BorderPane();

    private final TextField usernameField = new TextField();
    private final PasswordField passwordField = new PasswordField();
    private final Button loginBtn = new Button("Ingresar");
    private final Button helpBtn = new Button("Ayuda");
    private final Label messageLabel = new Label();

    public LoginView() {
        root.getStyleClass().add("root");
        root.setPadding(new Insets(18));

        VBox brand = new VBox(8);
        brand.getStyleClass().add("panel");
        brand.setPadding(new Insets(18));
        Text title = new Text(AppConfig.APP_NAME);
        title.getStyleClass().add("h1");
        Text subtitle = new Text("Aprende ecuaciones y verb to be con práctica y retos.");
        subtitle.getStyleClass().add("muted");

        brand.getChildren().addAll(title, subtitle, spacer(10), new Label("Consejo: si no existe tu usuario, se crea automáticamente."));
        brand.setMinWidth(360);

        VBox form = new VBox(12);
        form.getStyleClass().add("panel");
        form.setPadding(new Insets(22));
        form.setMaxWidth(440);

        Label h = new Label("Iniciar sesión");
        h.getStyleClass().add("h2");

        usernameField.setPromptText("Usuario (ej: maria_2026)");
        passwordField.setPromptText("Contraseña");

        HBox actions = new HBox(10, loginBtn, helpBtn);
        actions.setAlignment(Pos.CENTER_LEFT);

        messageLabel.getStyleClass().add("status");
        messageLabel.setWrapText(true);

        form.getChildren().addAll(h,
                new Label("Usuario"), usernameField,
                new Label("Contraseña"), passwordField,
                actions,
                messageLabel);

        StackPane center = new StackPane(form);
        center.setPadding(new Insets(10));

        root.setLeft(brand);
        root.setCenter(center);
    }

    private Region spacer(double h) {
        Region r = new Region();
        r.setMinHeight(h);
        return r;
    }

    @Override
    public Parent getRoot() {
        return root;
    }

    public TextField usernameField() { return usernameField; }
    public PasswordField passwordField() { return passwordField; }
    public Button loginBtn() { return loginBtn; }
    public Button helpBtn() { return helpBtn; }
    public Label messageLabel() { return messageLabel; }
}
