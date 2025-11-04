package org.example.polishnotationcalculatorpp;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

public class HelloController {

    private Calculator calculator = new Calculator();

    @FXML
    private TextField arithmeticExpression;

    @FXML
    private TextField postfixExpression;

    @FXML
    private TextField resultLine;

    @FXML
    private Button convertButton;

    @FXML
    private Button calculateButton;

    @FXML
    public void initialize() {

        String buttonStyle = """
            -fx-background-color: #FF69B4;
            -fx-text-fill: white;
            -fx-border-width: 0;
            -fx-background-radius: 5;
        """;

        String buttonHoverStyle = """
            -fx-background-color: #FFB6C1;
        """;

        convertButton.setStyle(buttonStyle);
        calculateButton.setStyle(buttonStyle);

        convertButton.setOnMouseEntered(e -> convertButton.setStyle(buttonStyle + buttonHoverStyle));
        convertButton.setOnMouseExited(e -> convertButton.setStyle(buttonStyle));

        calculateButton.setOnMouseEntered(e -> calculateButton.setStyle(buttonStyle + buttonHoverStyle));
        calculateButton.setOnMouseExited(e -> calculateButton.setStyle(buttonStyle));

        convertButton.setOnAction(event -> onConvertButtonClicked());
        calculateButton.setOnAction(event -> onCalculateButtonClicked());
    }

    private void onConvertButtonClicked() {
        try {
            String expr = arithmeticExpression.getText();
            if (expr == null || expr.trim().isEmpty()) {
                showError("Ошибка", "Введите арифметическое выражение");
                return;
            }

            String postfix = calculator.convertToPostfix(expr);
            postfixExpression.setText(postfix);

        } catch (Exception e) {
            showError("Ошибка преобразования", e.getMessage());
        }
    }

    private void onCalculateButtonClicked() {
        try {
            String expr = arithmeticExpression.getText();
            if (expr == null || expr.trim().isEmpty()) {
                showError("Ошибка", "Введите арифметическое выражение");
                return;
            }

            String postfix = calculator.convertToPostfix(expr);
            postfixExpression.setText(postfix);

            double result = calculator.evaluatePostfix(postfix);
            resultLine.setText(String.valueOf(result));

        } catch (Exception e) {
            showError("Ошибка вычисления", e.getMessage());
        }
    }

    private void showError(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}