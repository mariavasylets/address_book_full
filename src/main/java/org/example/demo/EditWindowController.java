package org.example.demo;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;


public class EditWindowController {
    @FXML
    private Button btnCancel;

    @FXML
    private Button btnOk;

    @FXML
    private TextField txtFieldPIB;

    @FXML
    private TextField txtFieldPhone;

    @FXML
    private Label txtPIB;

    @FXML
    private Label txtPh;

    private Person person;

    public Person getPerson() {
        return person;
    }

    public void setPerson(Person person) {
        this.person = person;

        if (person != null) {
            txtFieldPIB.setText(person.getPIB());
            txtFieldPhone.setText(person.getPHONE());
        }
    }

    @FXML
    void onOk(ActionEvent event) {
        person.setPIB(txtFieldPIB.getText());
        person.setPHONE(txtFieldPhone.getText());
        close(event);
    }

    @FXML
    void onCancel(ActionEvent event) {
        close(event);
    }

    private void close(ActionEvent event) {
        Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        stage.close();
    }


}
