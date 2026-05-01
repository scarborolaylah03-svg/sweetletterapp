package sweetletterapp;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class GameScreen {

    private Stage stage;
    private User user;

    public GameScreen(Stage stage, User user) {

        this.stage = stage;
        this.user = user;
    }

    public void show() {

        Label title =
                new Label("Mini Games");

        Label moneyLabel =
                new Label("Money: $" + user.getMoney());

        // 🎯 Guess Number
        Button guessBtn =
                new Button("Guess The Number");

        // ✂ Rock Paper Scissors
        Button rpsBtn =
                new Button("Rock Paper Scissors");

        // 🏠 Back
        Button backBtn =
                new Button("Back Home");

        // 🎯 Open Guess Number
        guessBtn.setOnAction(e -> {

            new GuessNumberGame(stage, user).show();
        });

        // ✂ Open RPS
        rpsBtn.setOnAction(e -> {

            new RockPaperScissorsGame(stage, user).show();
        });

        // 🏠 Home
        backBtn.setOnAction(e -> {

            new HomeScreen(stage, user).show();
        });

        VBox layout = new VBox(
                15,
                title,
                moneyLabel,
                guessBtn,
                rpsBtn,
                backBtn
        );

        layout.setStyle(
                "-fx-alignment: center;" +
                "-fx-padding: 20;" +
                "-fx-background-color: lavender;"
        );

        Scene scene =
                new Scene(layout, 400, 300);

        stage.setScene(scene);

        stage.setTitle("Mini Games");

        stage.show();
    }
}