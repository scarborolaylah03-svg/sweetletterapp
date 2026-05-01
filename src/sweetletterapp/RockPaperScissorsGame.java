package sweetletterapp;

import java.util.Random;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class RockPaperScissorsGame {

    private Stage stage;
    private User user;

    public RockPaperScissorsGame(Stage stage, User user) {

        this.stage = stage;
        this.user = user;
    }

    public void show() {

        Label title =
                new Label("Rock Paper Scissors");

        Label resultLabel =
                new Label("Choose your move!");

        Button rockBtn =
                new Button("Rock");

        Button paperBtn =
                new Button("Paper");

        Button scissorsBtn =
                new Button("Scissors");

        Button backBtn =
                new Button("Back");

        // 🎮 Game Logic
        rockBtn.setOnAction(e ->
                playGame("Rock", resultLabel));

        paperBtn.setOnAction(e ->
                playGame("Paper", resultLabel));

        scissorsBtn.setOnAction(e ->
                playGame("Scissors", resultLabel));

        // 🏠 Back
        backBtn.setOnAction(e -> {

            new GameScreen(stage, user).show();
        });

        VBox layout = new VBox(
                15,
                title,
                resultLabel,
                rockBtn,
                paperBtn,
                scissorsBtn,
                backBtn
        );

        layout.setStyle(
                "-fx-alignment: center;" +
                "-fx-padding: 20;" +
                "-fx-background-color: lavenderblush;"
        );

        Scene scene =
                new Scene(layout, 400, 350);

        stage.setScene(scene);

        stage.show();
    }

    private void playGame(
            String playerChoice,
            Label resultLabel) {

        String[] choices = {
                "Rock",
                "Paper",
                "Scissors"
        };

        Random random = new Random();

        String computerChoice =
                choices[random.nextInt(3)];

        String result = "";

        // 🤝 Tie
        if (playerChoice.equals(computerChoice)) {

            user.addMoney(1);

            result =
                    "Tie!\nComputer chose "
                    + computerChoice
                    + "\n+$1";
        }

        // 🎉 Win
        else if (

                (playerChoice.equals("Rock")
                        && computerChoice.equals("Scissors"))

             || (playerChoice.equals("Paper")
                        && computerChoice.equals("Rock"))

             || (playerChoice.equals("Scissors")
                        && computerChoice.equals("Paper"))
        ) {

            user.addMoney(1);

            result =
                    "You Win!\nComputer chose "
                    + computerChoice
                    + "\n+$1";
        }

        // ❌ Lose
        else {

            result =
                    "You Lost!\nComputer chose "
                    + computerChoice;
        }

        resultLabel.setText(result);
    }
}