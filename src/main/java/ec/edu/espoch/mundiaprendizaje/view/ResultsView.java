package ec.edu.espoch.mundiaprendizaje.view;

import ec.edu.espoch.mundiaprendizaje.model.Result;
import ec.edu.espoch.mundiaprendizaje.model.Topic;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public final class ResultsView implements BaseView {
    private final BorderPane root = new BorderPane();

    private final Button backBtn = new Button("← Volver");
    private final Button helpBtn = new Button("Ayuda");

    private final TableView<ResultRow> table = new TableView<>();

    public ResultsView() {
        root.getStyleClass().add("root");
        root.setPadding(new Insets(14));

        root.setTop(buildTop());
        root.setCenter(buildCenter());

        setupTable();
    }

    private Parent buildTop() {
        HBox top = new HBox(10);
        top.getStyleClass().add("topbar");
        top.setPadding(new Insets(10, 12, 10, 12));
        top.setAlignment(Pos.CENTER_LEFT);

        Label title = new Label("Resultados recientes");
        title.getStyleClass().add("h2");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        top.getChildren().addAll(backBtn, title, spacer, helpBtn);
        return top;
    }

    private Parent buildCenter() {
        VBox card = new VBox(10);
        card.getStyleClass().add("panel");
        card.setPadding(new Insets(14));
        card.getChildren().add(table);

        StackPane center = new StackPane(card);
        center.setPadding(new Insets(14, 0, 0, 14));
        return center;
    }

    private void setupTable() {
        TableColumn<ResultRow, String> colTopic = new TableColumn<>("Tema");
        colTopic.setCellValueFactory(c -> c.getValue().topic);

        TableColumn<ResultRow, String> colOk = new TableColumn<>("Estado");
        colOk.setCellValueFactory(c -> c.getValue().status);

        TableColumn<ResultRow, String> colPoints = new TableColumn<>("Puntos");
        colPoints.setCellValueFactory(c -> c.getValue().points);

        TableColumn<ResultRow, String> colAt = new TableColumn<>("Fecha");
        colAt.setCellValueFactory(c -> c.getValue().createdAt);

        table.getColumns().addAll(colTopic, colOk, colPoints, colAt);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        table.setPlaceholder(new Label("Aún no hay resultados. ¡Empieza a practicar!"));
    }

    public void setResults(java.util.List<Result> results) {
        var rows = results.stream().map(ResultRow::from).toList();
        table.setItems(FXCollections.observableArrayList(rows));
    }

    @Override
    public Parent getRoot() {
        return root;
    }

    public Button backBtn() { return backBtn; }
    public Button helpBtn() { return helpBtn; }

    public static final class ResultRow {
        final javafx.beans.property.SimpleStringProperty topic;
        final javafx.beans.property.SimpleStringProperty status;
        final javafx.beans.property.SimpleStringProperty points;
        final javafx.beans.property.SimpleStringProperty createdAt;

        private ResultRow(String topic, String status, String points, String createdAt) {
            this.topic = new javafx.beans.property.SimpleStringProperty(topic);
            this.status = new javafx.beans.property.SimpleStringProperty(status);
            this.points = new javafx.beans.property.SimpleStringProperty(points);
            this.createdAt = new javafx.beans.property.SimpleStringProperty(createdAt);
        }

        static ResultRow from(Result r) {
            String t = r.topic().name();
            if (r.topic() == Topic.LINEAR_EQUATIONS) t = "Ecuaciones 1er grado";
            if (r.topic() == Topic.QUADRATIC_EQUATIONS) t = "Ecuaciones 2do grado";
            if (r.topic() == Topic.VERB_TO_BE) t = "Verb To Be";
            String s = r.correct() ? "Correcto" : "Incorrecto";
            return new ResultRow(t, s, String.valueOf(r.points()), r.createdAt());
        }
    }
}
