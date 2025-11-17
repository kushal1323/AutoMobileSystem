package com.example.autopurchase.ui;

import com.example.autopurchase.dao.VehicleDAO;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class DealerWindow {

    @FXML private ComboBox<String> typeBox;
    @FXML private TextField brandField;
    @FXML private TextField modelField;
    @FXML private TextField priceField;
    @FXML private TextField quantityField;
    @FXML private Button addBtn;

    @FXML
    public void initialize() {
        typeBox.getItems().addAll("2-WHEELER", "4-WHEELER");
    }

    @FXML
    public void addVehicle() {
        try {
            String type = typeBox.getValue();
            String brand = brandField.getText();
            String model = modelField.getText();
            int price = Integer.parseInt(priceField.getText());
            int qty = Integer.parseInt(quantityField.getText());

            boolean ok = VehicleDAO.addVehicle(type, brand, model, price, qty);

            if (ok) show("Vehicle added!");
            else show("Failed to add vehicle.");

        } catch (Exception e) {
            e.printStackTrace();
            show("Error!");
        }
    }

    @FXML
    public void logout() {
        try {
            Stage stage = (Stage) typeBox.getScene().getWindow();

            Scene loginScene = new Scene(
                    FXMLLoader.load(getClass().getResource("/ui/login.fxml"))
            );

            // 🔥 Apply Dark Mode when going back to Login
            loginScene.getStylesheets().add(getClass().getResource("/style.css").toExternalForm());

            stage.setScene(loginScene);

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
