package com.example.csc325_firebase_webview_auth.view;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginController {

    @FXML private TextField emailField;
    @FXML private PasswordField passwordField;
    @FXML private Label errorLabel;

    @FXML
    public void handleLogin() {
        String email    = emailField.getText().trim();
        String password = passwordField.getText();

        if (email.isEmpty() || password.isEmpty()) {
            errorLabel.setText("Please fill in all fields.");
            return;
        }

        // Firebase auth disabled becuase im having trouble with it

        System.out.println("Login attempt: " + email);

        // For now, any non-empty credentials go to main view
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
