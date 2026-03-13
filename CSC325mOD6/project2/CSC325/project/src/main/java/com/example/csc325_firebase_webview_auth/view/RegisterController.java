package com.example.csc325_firebase_webview_auth.view;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class RegisterController {

    @FXML private TextField     firstNameField;
    @FXML private TextField     lastNameField;
    @FXML private TextField     emailField;
    @FXML private TextField     phoneField;
    @FXML private PasswordField passwordField;
    @FXML private PasswordField confirmPassField;
    @FXML private Label         errorLabel;

    @FXML
    public void handleRegister() {
        String firstName = firstNameField.getText().trim();
        String lastName  = lastNameField.getText().trim();
        String email     = emailField.getText().trim();
        String phone     = phoneField.getText().trim();
        String password  = passwordField.getText();
        String confirm   = confirmPassField.getText();

        // Basic validation
        if (firstName.isEmpty() || lastName.isEmpty() || email.isEmpty() || password.isEmpty()) {
            errorLabel.setText("Please fill in all required fields.");
            return;
        }
        if (!password.equals(confirm)) {
            errorLabel.setText("Passwords do not match.");
            return;
        }
        if (password.length() < 6) {
            errorLabel.setText("Password must be at least 6 characters.");
            return;
        }

        // Firebase registration disabled fore now becuase it is giving me a little trouble i will work on it

        System.out.println("Registering user: " + email);

        // On success go back to main view
        try {
            App.setRoot("/files/AccessFBView.fxml");
        } catch (Exception e) {
            errorLabel.setText("Error loading main view.");
            e.printStackTrace();
        }
    }

    @FXML
    public void handleBack() {
        try {
            App.setRoot("/files/AccessFBView.fxml");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
