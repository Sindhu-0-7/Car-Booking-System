package com.carbooking;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class CarBookingSystem extends Application {

    @Override
    public void start(Stage primaryStage) {
        // Title Label
        Label titleLabel = new Label("🚗 Online Car Booking System");
        titleLabel.setStyle("-fx-font-size: 22px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        // Car Selection
        Label carLabel = new Label("Select Car:");
        ComboBox<String> carBox = new ComboBox<>();
        carBox.getItems().addAll("Sedan", "SUV", "Hatchback", "Luxury");
        carBox.setPromptText("Choose a car");

        // Full Name
        Label nameLabel = new Label("Full Name:");
        TextField nameField = new TextField();
        nameField.setPromptText("Enter your full name");

        // Number of Days
        Label daysLabel = new Label("Number of Days:");
        TextField daysField = new TextField();
        daysField.setPromptText("Enter number of days");

        // Book Button
        Button bookBtn = new Button("Book Now");
        bookBtn.setStyle("-fx-background-color: #27ae60; -fx-text-fill: white; -fx-font-weight: bold; "
                        + "-fx-padding: 8 16; -fx-background-radius: 8;");

        // Output Area
        TextArea outputArea = new TextArea();
        outputArea.setEditable(false);
        outputArea.setStyle("-fx-control-inner-background: #f9f9f9; -fx-font-size: 14px;");

        // Button Action
        bookBtn.setOnAction(e -> {
            String car = carBox.getValue();
            String name = nameField.getText();
            String daysText = daysField.getText();

            if (car == null || name.isEmpty() || daysText.isEmpty()) {
                outputArea.setText("⚠️ Please fill all fields.");
                return;
            }

            try {
                int days = Integer.parseInt(daysText);
                if (days <= 0) {
                    outputArea.setText("⚠️ Number of days must be positive.");
                    return;
                }

                double pricePerDay;
                switch (car) {
                    case "SUV": pricePerDay = 2500; break;
                    case "Luxury": pricePerDay = 5000; break;
                    case "Hatchback": pricePerDay = 1500; break;
                    default: pricePerDay = 2000;
                }

                double total = pricePerDay * days;
                outputArea.setText("✅ Booking Confirmed!\n\n"
                        + "Name: " + name + "\n"
                        + "Car: " + car + "\n"
                        + "Days: " + days + "\n"
                        + "Total Price: ₹" + total);
            } catch (NumberFormatException ex) {
                outputArea.setText("⚠️ Please enter a valid number for days.");
            }
        });

        // Layout
        VBox root = new VBox(10, titleLabel,
                new HBox(10, carLabel, carBox),
                new HBox(10, nameLabel, nameField),
                new HBox(10, daysLabel, daysField),
                bookBtn, outputArea);
        root.setPadding(new Insets(20));
        root.setStyle("-fx-background-color: #ecf0f1; -fx-font-family: 'Segoe UI';");

        // Scene & Stage
        Scene scene = new Scene(root, 400, 400);
        primaryStage.setTitle("Car Booking System");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
