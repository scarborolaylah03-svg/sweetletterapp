package sweetletterapp;

import java.util.Random;

import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class GuessNumberGame {

    private Stage stage;
    private User user;

    // 🎯 Persistent random number
    private int secretNumber;

    public GuessNumberGame(Stage stage, User user) {

        this.stage = stage;
        this.user = user;

        generateNewNumber();
    }

    // 🔄 Generate new random number
    private void generateNewNumber() {

        Random rand = new Random();

        secretNumber = rand.nextInt(10) + 1;
    }

    public void show() {

        Label moneyLabel =
                new Label("Money: $" + user.getMoney());

        Label instructions =
                new Label("Guess a number from 1 - 10");

        TextField guessField = new TextField();

        Button guessBtn = new Button("Guess");

        Label resultLabel = new Label("");

        Button backBtn = new Button("Back Home");

        // 🎯 Guess logic
        guessBtn.setOnAction(e -> {

            try {

                int guess =
                        Integer.parseInt(guessField.getText());

                // ✅ Correct guess
                if (guess == secretNumber) {

                    user.addMoney(2);

                    resultLabel.setText(
                            "Correct! You earned $2!"
                    );

                    moneyLabel.setText(
                            "Money: $" + user.getMoney()
                    );

                    // 🔄 NEW NUMBER
                    generateNewNumber();
                }

                // ❌ Wrong guess
                else {

                    resultLabel.setText(
                            "Wrong! Try again!"
                    );
                }

                // Clear input
                guessField.clear();
            }

            catch (NumberFormatException ex) {

                resultLabel.setText(
                        "Enter a valid number!"
                );
            }
        });

        // 🏠 Back button
        backBtn.setOnAction(e -> {

            new HomeScreen(stage, user).show();
        });

        VBox layout = new VBox(
                15,
                moneyLabel,
                instructions,
                guessField,
                guessBtn,
                resultLabel,
                backBtn
        );

        layout.setStyle(
                "-fx-padding: 20;" +
                "-fx-alignment: center;" +
                "-fx-background-color: lightblue;"
        );

        Scene scene = new Scene(layout, 400, 300);

        stage.setScene(scene);
        stage.setTitle("Guess The Number");
        stage.show();
    }
}