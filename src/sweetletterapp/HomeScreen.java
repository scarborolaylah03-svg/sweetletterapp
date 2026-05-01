package sweetletterapp;

import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class HomeScreen {

    private Stage stage;
    private User user;

    public HomeScreen(Stage stage, User user) {

        this.stage = stage;
        this.user = user;
    }

    public void show() {

        // 💰 Money display
        Label moneyLabel =
                new Label("Bank: $" + user.getMoney());

        // 🎭 Buttons
        Button avatarBtn =
                new Button("Customize Avatar");

        Button guessBtn =
                new Button("Guess The Number");
        
        Button rpsBtn = 
        		new Button("Rock Paper Scissors");

        Button storeBtn =
                new Button("Gift Store");

        Button letterBtn =
                new Button("Write Letter");

        // 🔒 Lock buttons until avatar created
        if (user.getAvatar() == null) {

            guessBtn.setDisable(true);
            rpsBtn.setDisable(true);
            storeBtn.setDisable(true);
            letterBtn.setDisable(true);
        }

        // 🎨 Avatar button
        avatarBtn.setOnAction(e -> {

            // Create avatar ONLY once
            if (user.getAvatar() == null) {

                Avatar avatar = new Avatar();

                new AvatarScreen(stage, avatar, user).show();
            }

            // Avatar already exists
            else {

                Alert alert =
                        new Alert(Alert.AlertType.INFORMATION);

                alert.setTitle("Avatar Already Created");

                alert.setHeaderText(null);

                alert.setContentText(
                        "Your avatar is already saved!"
                );

                alert.showAndWait();
            }
        });

        // 🎮 Game button
        guessBtn.setOnAction(e -> {

            new GuessNumberGame(stage, user).show();
        });

        rpsBtn.setOnAction(e -> {

            new RockPaperScissorsGame(stage, user).show();
        });

        // 🛒 Store button
        storeBtn.setOnAction(e -> {

            new StoreScreen(stage, user).show();
        });

        // 💌 Letter button
        letterBtn.setOnAction(e -> {

            new LetterScreen(stage, user).show();
        });

        VBox layout = new VBox(
                15,
                moneyLabel,
                avatarBtn,
                guessBtn,
                rpsBtn,
                storeBtn,
                letterBtn
        );

        layout.setStyle(
                "-fx-alignment: center;" +
                "-fx-padding: 20;" +
                "-fx-background-color: lavender;"
        );

        Scene scene = new Scene(layout, 400, 350);

        stage.setScene(scene);

        stage.setTitle("Sweet Letter App");

        stage.show();
    }
}