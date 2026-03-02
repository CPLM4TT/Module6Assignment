package com.example.csc325_firebase_webview_auth.view;

import com.google.firebase.auth.FirebaseAuthException;
import com.google.firebase.auth.UserRecord;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import java.util.HashMap;
import java.util.Map;

public class LoginController {

    @FXML private TextField     loginEmail;
    @FXML private PasswordField loginPassword;
    @FXML private Label         loginMessage;

    @FXML private TextField     regName;
    @FXML private TextField     regMajor;
    @FXML private TextField     regAge;
    @FXML private TextField     regEmail;
    @FXML private PasswordField regPassword;
    @FXML private Label         regMessage;

    @FXML
    private void handleLogin() {
        if (loginEmail.getText().isEmpty() || loginPassword.getText().isEmpty()) {
            loginMessage.setText("Please enter email and password.");
            return;
        }
        // Firebase Admin SDK doesn't support password sign-in client-side.
        // Navigate to the existing AccessFBView screen on successful input.
        try {
            App.setRoot("/files/AccessFBView.fxml");
        } catch (Exception e) {
            loginMessage.setText("Error: " + e.getMessage());
        }
    }

    @FXML
    private void handleRegister() {
        if (regName.getText().isEmpty() || regMajor.getText().isEmpty()
                || regAge.getText().isEmpty() || regEmail.getText().isEmpty()
                || regPassword.getText().isEmpty()) {
            regMessage.setText("Please fill in all fields.");
            return;
        }

        try {
            // 1. Create user in Firebase Auth
            UserRecord.CreateRequest request = new UserRecord.CreateRequest()
                    .setEmail(regEmail.getText())
                    .setPassword(regPassword.getText())
                    .setDisplayName(regName.getText());

            UserRecord newUser = App.fauth.createUser(request);

            // 2. Save student info to Firestore (same collection as existing code)
            Map<String, Object> data = new HashMap<>();
            data.put("Name",  regName.getText());
            data.put("Major", regMajor.getText());
            data.put("Age",   Integer.parseInt(regAge.getText()));

            App.fstore.collection("References").document(newUser.getUid()).set(data);

            regMessage.setStyle("-fx-text-fill: green;");
            regMessage.setText("Account created! Please sign in.");

        } catch (FirebaseAuthException e) {
            regMessage.setText("Auth error: " + e.getMessage());
        } catch (Exception e) {
            regMessage.setText("Error: " + e.getMessage());
        }
    }
}