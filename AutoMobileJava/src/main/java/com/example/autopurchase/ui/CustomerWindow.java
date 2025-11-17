package com.example.autopurchase.ui;

import com.example.autopurchase.dao.VehicleDAO;
import com.example.autopurchase.model.Vehicle;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ListView;
import javafx.stage.Stage;

public class CustomerWindow {

    private void show(String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setContentText(msg);
        a.show();
    }

    @FXML private ListView<String> list;

    @FXML
    public void initialize() {
        try {
            for (Vehicle v : VehicleDAO.getAll()) {
                String status = v.getQuantity() > 0 ? "" : " (SOLD OUT)";
                list.getItems().add(v.getBrand() + " - Rs " + v.getPrice() + status);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void logout() {
        try {
            Stage stage = (Stage) list.getScene().getWindow();

            Scene loginScene = new Scene(
                    FXMLLoader.load(getClass().getResource("/ui/login.fxml"))
            );

            // 🔥 Apply Dark Mode CSS when returning to login
            loginScene.getStylesheets().add(getClass().getResource("/style.css").toExternalForm());

            stage.setScene(loginScene);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void purchase() {
        try {
            int index = list.getSelectionModel().getSelectedIndex();

            if (index < 0) {
                show("Select a vehicle first!");
                return;
            }

            Vehicle v = VehicleDAO.getAll().get(index);

            if (v.getQuantity() <= 0) {
                show("This vehicle is SOLD OUT.");
                return;
            }

            // URL of your Razorpay payment page
            String baseUrl = "https://razorpay-t.vercel.app/";

            // Pass amount & name to your payment page
            String finalUrl = baseUrl
                    + "?amount=" + v.getPrice()
                    + "&vehicle=" + java.net.URLEncoder.encode(v.getBrand(), "UTF-8");

            // Open browser
            java.awt.Desktop.getDesktop().browse(new java.net.URI(finalUrl));

            show("Razorpay payment opened. Complete payment in your browser.");

            // TODO: you should confirm payment via webhook before reducing stock
            VehicleDAO.reduceQuantity(v.getId());

            refreshList();

        } catch (Exception e) {
            e.printStackTrace();
            show("Error opening Razorpay checkout!");
        }
    }

    private void refreshList() throws Exception {
        list.getItems().clear();
        for (Vehicle v : VehicleDAO.getAll()) {
            String status = v.getQuantity() > 0 ? "" : " (SOLD OUT)";
            list.getItems().add(v.getBrand() + " - Rs " + v.getPrice() + status);
        }
    }
}
