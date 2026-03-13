package com.example.csc325_firebase_webview_auth.view;

import com.example.csc325_firebase_webview_auth.model.Person;
import com.example.csc325_firebase_webview_auth.viewmodel.AccessDataViewModel;

import java.io.IOException;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class AccessFBView {

    // Form fields
    @FXML private TextField nameField;
    @FXML private TextField lastNameField;
    @FXML private TextField departmentField;
    @FXML private TextField majorField;
    @FXML private TextField emailField;
    @FXML private TextField imageURLField;

    // Buttons
    @FXML private Button writeButton;
    @FXML private Button clearButton;
    @FXML private Button deleteButton;
    @FXML private Button editButton;

    // Table
    @FXML private TableView<Person> tableView;
    @FXML private TableColumn<Person, String> colId;
    @FXML private TableColumn<Person, String> colFirstName;
    @FXML private TableColumn<Person, String> colLastName;
    @FXML private TableColumn<Person, String> colDepartment;
    @FXML private TableColumn<Person, String> colMajor;
    @FXML private TableColumn<Person, String> colEmail;

    // Status bar
    @FXML private Label statusLabel;

    private ObservableList<Person> listOfUsers = FXCollections.observableArrayList();
    private int idCounter = 1;

    @FXML
    public void initialize() {
        colFirstName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colMajor.setCellValueFactory(new PropertyValueFactory<>("major"));
        tableView.setItems(listOfUsers);

        AccessDataViewModel vm = new AccessDataViewModel();
        nameField.textProperty().bindBidirectional(vm.userNameProperty());
        majorField.textProperty().bindBidirectional(vm.userMajorProperty());
        writeButton.disableProperty().bind(vm.isWritePossibleProperty().not());
    }

    // ── BUTTON HANDLERS ─────────────────────────────────────────

    @FXML
    private void addRecord(ActionEvent event) {
        String name = nameField.getText().trim();
        String major = majorField.getText().trim();
        if (name.isEmpty()) {
            setStatus("Please enter at least a First Name.");
            return;
        }
        Person p = new Person(name, major, 0);
        listOfUsers.add(p);
        setStatus("Record added: " + name);
        clearFields(event);
    }

    @FXML
    private void clearFields(ActionEvent event) {
        nameField.clear();
        if (lastNameField   != null) lastNameField.clear();
        if (departmentField != null) departmentField.clear();
        majorField.clear();
        if (emailField   != null) emailField.clear();
        if (imageURLField != null) imageURLField.clear();
        setStatus("Fields cleared.");
    }

    @FXML
    private void deleteRecord(ActionEvent event) {
        Person selected = tableView.getSelectionModel().getSelectedItem();
        if (selected != null) {
            listOfUsers.remove(selected);
            setStatus("Record deleted.");
        } else {
            setStatus("Select a row to delete.");
        }
    }

    @FXML
    private void editRecord(ActionEvent event) {
        Person selected = tableView.getSelectionModel().getSelectedItem();
        if (selected != null) {
            nameField.setText(selected.getName());
            majorField.setText(selected.getMajor());
            listOfUsers.remove(selected);
            setStatus("Editing: " + selected.getName());
        } else {
            setStatus("Select a row to edit.");
        }
    }

    // ── MENU HANDLERS ───────────────────────────────────────────

    @FXML
    private void menuSignIn() {
        try {
            App.setRoot("/files/Login.fxml");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void menuRegister() {
        try {
            App.setRoot("/files/Register.fxml");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void menuClose() {
        javafx.application.Platform.exit();
    }

    @FXML
    private void menuAbout() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("About");
        alert.setHeaderText("FSC CSC325 — Full Stack Project");
        alert.setContentText("Student Records System\nVersion 1.0.0\n\nBuilt with JavaFX + Firebase");
        alert.showAndWait();
    }

    // ── HELPERS ─────────────────────────────────────────────────

    private void setStatus(String msg) {
        if (statusLabel != null) statusLabel.setText(msg);
    }
}
