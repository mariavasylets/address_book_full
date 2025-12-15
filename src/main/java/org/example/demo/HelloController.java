package org.example.demo;

import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.Optional;
import java.util.ResourceBundle;

public class HelloController implements Initializable {

    @FXML
    private Button btnAdd;

    @FXML
    private Button btnDelete;

    @FXML
    private Button btnEdit;

    @FXML
    private Button btnExit;

    @FXML
    private Button btnOther;

    @FXML
    private Button btnSearch;

    @FXML
    private TableColumn<Person, String> columPIB;

    @FXML
    private TableColumn<Person, String> columPhone;

    @FXML
    private Label labelCount;

    @FXML
    private VBox scenePane;

    @FXML
    private TableView<Person> tableAddressBook;

    @FXML
    private TextField txtSearch;

    private ObservableList<Person> backupList;

    @FXML
    private Label label;

    private CollectionAddressBook collectionAddreddBook = new CollectionAddressBook();

    private FXMLLoader editLoader;
    private EditWindowController editController;
    private Parent editRoot;
    private Stage editStage;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        collectionAddreddBook.getPersonList().addListener((ListChangeListener<Person>) change ->
                labelCount.setText("Кількість записів: " + collectionAddreddBook.getPersonList().size())
        );

        columPIB.setCellValueFactory(new PropertyValueFactory<>("PIB"));
        columPhone.setCellValueFactory(new PropertyValueFactory<>("PHONE"));

        collectionAddreddBook.testData();
        backupList = FXCollections.observableArrayList();
        backupList.addAll(collectionAddreddBook.getPersonList());
        tableAddressBook.setItems(collectionAddreddBook.getPersonList());

        try {
            editLoader = new FXMLLoader(HelloApplication.class.getResource("editWindow.fxml"));
            editRoot = editLoader.load();
            editController = editLoader.getController();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void showDialog() {
        if (editStage == null) {
            editStage = new Stage();
            editStage.initModality(Modality.WINDOW_MODAL);
            editStage.initOwner(btnAdd.getScene().getWindow());
            editStage.setScene(new Scene(editRoot));
            editStage.setResizable(false);
            editStage.setTitle("Редагування запису");
        }
        editStage.showAndWait();
    }

    @FXML
    void onActionButtons(ActionEvent event) {

        Button clickedButton = (Button) event.getSource();

        switch (clickedButton.getId()) {

            case "btnAdd":
                editController.setPerson(new Person());
                showDialog();
                collectionAddreddBook.add(editController.getPerson());
                break;

            case "btnEdit":
                Person selected = tableAddressBook.getSelectionModel().getSelectedItem();
                if (selected != null) {
                    editController.setPerson(selected);
                    showDialog();
                }
                break;

            case "btnDelete":
                Person p = tableAddressBook.getSelectionModel().getSelectedItem();
                if (p != null) {
                    collectionAddreddBook.delete(p);
                }
                break;
        }
    }

    @FXML
    void actionSearch(ActionEvent event) {
        collectionAddreddBook.getPersonList().clear();

        for (Person person : backupList) {

            if (person.getPIB().toLowerCase()
                    .contains(txtSearch.getText().toLowerCase())
                    ||
                    person.getPHONE().toLowerCase()
                            .contains(txtSearch.getText().toLowerCase())
            ) {
                collectionAddreddBook.getPersonList().add(person);
            }
        }
    }

    @FXML
    void openOtherLabs() {
        try {
            FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource("otherLabs.fxml"));
            Stage stage = new Stage();
            Scene scene = new Scene(loader.load(), 600, 600);
            stage.setTitle("Other Labs");
            stage.setScene(scene);

            stage.initModality(Modality.WINDOW_MODAL);
            stage.initOwner(btnOther.getScene().getWindow());

            stage.show();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}