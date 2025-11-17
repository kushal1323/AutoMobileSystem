package com.example.autopurchase.ui;

import com.example.autopurchase.dao.UserDAO;
import com.example.autopurchase.model.User;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class LoginController {

    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;

    public void login() {
        try {
            User u = UserDAO.login(
                    usernameField.getText(),
                    passwordField.getText()
            );

            if (u == null) {
                show("Invalid login!");
                return;
            }

            Stage stage = (Stage) usernameField.getScene().getWindow();

            if (u.getRole().equals("DEALER")) {

                Scene dealerScene = new Scene(
                        FXMLLoader.load(getClass().getResource("/ui/dealer.fxml"))
                );

                // 🔥 APPLY DARK MODE CSS HERE
                dealerScene.getStylesheets().add(getClass().getResource("/style.css").toExternalForm());

                stage.setScene(dealerScene);

            } else {

                Scene customerScene = new Scene(
                        FXMLLoader.load(getClass().getResource("/ui/customer.fxml"))
                );

                // 🔥 APPLY DARK MODE CSS HERE
                customerScene.getStylesheets().add(getClass().getResource("/style.css").toExternalForm());

                stage.setScene(customerScene);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void show(String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setContentText(msg);
        a.show();
    }
}
