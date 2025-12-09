package org.example.demo;

import javafx.fxml.FXML;
import javafx.scene.control.*;

public class OtherLabsController {

    @FXML private CheckBox chb1, chb2, chb3;
    @FXML private Label lblCheckBoxAnswer;

    @FXML private ChoiceBox<String> choiceBox;
    @FXML private Label lblChoiceAnswer;

    @FXML private ComboBox<String> comboBox;
    @FXML private Label lblComboAnswer;

    @FXML private RadioButton rbLayout, rbCode, rbHierarchy, rbProperties;
    @FXML private Label lblRadioAnswer;

    private ToggleGroup toggleGroup;

    private boolean checkBoxAnswerCorrect = false;
    private boolean choiceBoxAnswerCorrect = false;
    private boolean comboBoxAnswerCorrect = false;
    private boolean radioAnswerCorrect = false;

    @FXML
    public void initialize() {
        choiceBox.getItems().addAll("Правильно", "Неправильно");
        comboBox.getItems().addAll("BorderPane", "AnchorPane", "VBox", "HBox");

        toggleGroup = new ToggleGroup();
        rbLayout.setToggleGroup(toggleGroup);
        rbCode.setToggleGroup(toggleGroup);
        rbHierarchy.setToggleGroup(toggleGroup);
        rbProperties.setToggleGroup(toggleGroup);

    }

    @FXML
    void checkBoxAnswer() {
        checkBoxAnswerCorrect = chb1.isSelected() && !chb2.isSelected() && chb3.isSelected();
        lblCheckBoxAnswer.setText(checkBoxAnswerCorrect ? "Правильно" : "Не правильно");
    }

    @FXML
    void choiceBoxAnswer() {
        choiceBoxAnswerCorrect = "Правильно".equals(choiceBox.getValue());
        lblChoiceAnswer.setText(choiceBoxAnswerCorrect ? "Правильно" : "Не правильно");
    }

    @FXML
    void comboBoxAnswer() {
        comboBoxAnswerCorrect = "VBox".equals(comboBox.getValue());
        lblComboAnswer.setText(comboBoxAnswerCorrect ? "Правильно" : "Не правильно");
    }

    @FXML
    void radioAnswer() {
        if (toggleGroup.getSelectedToggle() != null) {
            radioAnswerCorrect = "Hierarchy".equals(((RadioButton) toggleGroup.getSelectedToggle()).getText());
            lblRadioAnswer.setText(radioAnswerCorrect ? "Правильно" : "Не правильно");
        }
    }

    @FXML
    void calculateTotalScore() {

        int score = 0;
        if (checkBoxAnswerCorrect) score++;
        if (choiceBoxAnswerCorrect) score++;
        if (comboBoxAnswerCorrect) score++;
        if (radioAnswerCorrect) score++;

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Результат");
        alert.setHeaderText("Підсумкова оцінка");
        alert.setContentText("Ваш результат: " + score + "/4");
        alert.showAndWait();
    }


}
