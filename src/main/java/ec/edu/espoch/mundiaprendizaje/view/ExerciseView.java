package ec.edu.espoch.mundiaprendizaje.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Text;

public final class ExerciseView implements BaseView {
    private final BorderPane root = new BorderPane();

    private final Button backBtn = new Button("← Volver");
    private final Button helpBtn = new Button("Ayuda");
    private final ToggleButton langToggle = new ToggleButton("ES");

    private final Label titleLabel = new Label("Ejercicio");
    private final Text promptText = new Text();
    private final TextField answerField = new TextField();
    private final VBox optionsBox = new VBox(8);
    private final ToggleGroup optionsGroup = new ToggleGroup();

    private final Button submitBtn = new Button("Enviar");
    private final Button nextBtn = new Button("Siguiente");
    private final Label feedbackLabel = new Label();

    public ExerciseView() {
        root.getStyleClass().add("root");
        root.setPadding(new Insets(14));

        root.setTop(buildTop());
        root.setCenter(buildCenter());
        root.setBottom(buildBottom());
    }

    private Parent buildTop() {
        HBox top = new HBox(10);
        top.getStyleClass().add("topbar");
        top.setPadding(new Insets(10, 12, 10, 12));
        top.setAlignment(Pos.CENTER_LEFT);

        titleLabel.getStyleClass().add("h2");
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        langToggle.getStyleClass().add("chip");
        helpBtn.getStyleClass().add("secondary");

        top.getChildren().addAll(backBtn, titleLabel, spacer, new Label("Idioma:"), langToggle, helpBtn);
        return top;
    }

    private Parent buildCenter() {
        VBox card = new VBox(12);
        card.getStyleClass().add("panel");
        card.setPadding(new Insets(18));
        card.setMaxWidth(900);

        promptText.getStyleClass().add("prompt");
        promptText.wrappingWidthProperty().set(860);

        answerField.setPromptText("Escribe tu respuesta aquí…");

        optionsBox.setVisible(false);
        optionsBox.setManaged(false);

        feedbackLabel.getStyleClass().add("status");
        feedbackLabel.setWrapText(true);

        card.getChildren().addAll(promptText, answerField, optionsBox, feedbackLabel);

        StackPane center = new StackPane(card);
        center.setPadding(new Insets(14, 0, 0, 14));
        return center;
    }

    private Parent buildBottom() {
        HBox bottom = new HBox(10);
        bottom.setPadding(new Insets(10, 12, 10, 12));
        bottom.setAlignment(Pos.CENTER_RIGHT);

        submitBtn.getStyleClass().add("primary");
        nextBtn.getStyleClass().add("secondary");

        bottom.getChildren().addAll(submitBtn, nextBtn);
        return bottom;
    }

    @Override
    public Parent getRoot() {
        return root;
    }

    public Button backBtn() { return backBtn; }
    public Button helpBtn() { return helpBtn; }
    public ToggleButton langToggle() { return langToggle; }
    public Label titleLabel() { return titleLabel; }
    public Text promptText() { return promptText; }
    public TextField answerField() { return answerField; }
    public VBox optionsBox() { return optionsBox; }
    public ToggleGroup optionsGroup() { return optionsGroup; }
    public Button submitBtn() { return submitBtn; }
    public Button nextBtn() { return nextBtn; }
    public Label feedbackLabel() { return feedbackLabel; }

    public void showMultipleChoice(String[] options) {
        optionsBox.getChildren().clear();
        for (String opt : options) {
            RadioButton rb = new RadioButton(opt);
            rb.setToggleGroup(optionsGroup);
            rb.getStyleClass().add("radio");
            optionsBox.getChildren().add(rb);
        }
        optionsBox.setVisible(true);
        optionsBox.setManaged(true);
        answerField.setVisible(false);
        answerField.setManaged(false);
    }

    public void showFreeText() {
        optionsBox.getChildren().clear();
        optionsBox.setVisible(false);
        optionsBox.setManaged(false);
        answerField.setVisible(true);
        answerField.setManaged(true);
    }
}
