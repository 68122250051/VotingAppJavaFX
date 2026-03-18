package ssru.cs.group5;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.chart.PieChart;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class VotingApp extends Application {

    // เก็บตัวเลือก
    ObservableList<Option> options = FXCollections.observableArrayList();

    // Components
    TableView<Option> table = new TableView<>();
    ComboBox<String> comboBox = new ComboBox<>();
    PieChart chart = new PieChart();

    @Override
    public void start(Stage stage) {

        // ===== ส่วนเพิ่มตัวเลือก =====
        TextField optionField = new TextField();
        optionField.setPromptText("ใส่ชื่อตัวเลือก");

        Button addButton = new Button("เพิ่มตัวเลือก");

        addButton.setOnAction(e -> {
            String name = optionField.getText();

            if (!name.isEmpty()) {
                Option op = new Option(name, 0);
                options.add(op);

                comboBox.getItems().add(name);

                optionField.clear();
                updateChart();
            }
        });

        HBox addBox = new HBox(10, optionField, addButton);


        // ===== ส่วนโหวต =====
        comboBox.setPromptText("เลือกตัวเลือก");

        Button voteButton = new Button("โหวต");

        voteButton.setOnAction(e -> {

            String selected = comboBox.getValue();

            for (Option op : options) {

                if (op.getName().equals(selected)) {
                    op.setVotes(op.getVotes() + 1);
                }

            }

            table.refresh();
            updateChart();
        });

        HBox voteBox = new HBox(10, comboBox, voteButton);


        // ===== TableView =====

        TableColumn<Option, String> nameCol = new TableColumn<>("ตัวเลือก");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));

        TableColumn<Option, Integer> voteCol = new TableColumn<>("คะแนนโหวต");
        voteCol.setCellValueFactory(new PropertyValueFactory<>("votes"));

        table.getColumns().addAll(nameCol, voteCol);
        table.setItems(options);


        // ===== Chart =====
        chart.setTitle("ผลโหวต");


        // ===== Reset Button =====
        Button resetButton = new Button("รีเซ็ต");

        resetButton.setOnAction(e -> {

            for (Option op : options) {
                op.setVotes(0);
            }

            table.refresh();
            updateChart();
        });


        // ===== Layout =====
        VBox root = new VBox(15);

        root.setPadding(new Insets(20));

        root.getChildren().addAll(
                new Label("เพิ่มตัวเลือก"),
                addBox,
                new Label("โหวต"),
                voteBox,
                table,
                chart,
                resetButton
        );

        Scene scene = new Scene(root, 500, 600);

        stage.setTitle("Voting Application");
        stage.setScene(scene);
        stage.show();
    }


    // ===== Update Chart =====
    private void updateChart() {

        chart.getData().clear();

        for (Option op : options) {

            chart.getData().add(
                    new PieChart.Data(
                            op.getName(),
                            op.getVotes()
                    )
            );
        }
    }


    // ===== Class Option =====
    public static class Option {

        private String name;
        private int votes;

        public Option(String name, int votes) {
            this.name = name;
            this.votes = votes;
        }

        public String getName() {
            return name;
        }

        public int getVotes() {
            return votes;
        }

        public void setVotes(int votes) {
            this.votes = votes;
        }
    }


    public static void main(String[] args) {
        launch();
    }
}