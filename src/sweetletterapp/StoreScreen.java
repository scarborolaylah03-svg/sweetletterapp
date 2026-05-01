package sweetletterapp;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class StoreScreen {

    private Stage stage;
    private User user;

    public StoreScreen(Stage stage, User user) {

        this.stage = stage;
        this.user = user;
    }

    public void show() {

        // 💰 Money display
        Label moneyLabel =
                new Label("Money: $" + user.getMoney());

        // 🎁 Inventory display
        Label inventoryLabel = new Label(

                "Roses: " + user.getRoses() +

                "\nLilies: " + user.getLilies() +

                "\nSunflowers: " + user.getSunflowers() +

                "\nDaisies: " + user.getDaisies() +

                "\nChocolate: " + user.getChocolates() +

                "\nVanilla Cupcakes: "
                        + user.getVanillaCupcakes() +

                "\nChocolate Cupcakes: "
                        + user.getChocolateCupcakes() +

                "\nStrawberry Cupcakes: "
                        + user.getStrawberryCupcakes()
        );

        // 🌸 Flower buttons
        Button rosesBtn =
                new Button("Buy Roses ($15)");

        Button liliesBtn =
                new Button("Buy Lilies ($15)");

        Button sunflowerBtn =
                new Button("Buy Sunflowers ($15)");

        Button daisiesBtn =
                new Button("Buy Daisies ($15)");

        // 🍫 Chocolate button
        Button chocolateBtn =
                new Button("Buy Chocolate ($5)");

        // 🧁 Cupcake buttons
        Button vanillaBtn =
                new Button("Buy Vanilla Cupcake ($3)");

        Button chocolateCupcakeBtn =
                new Button("Buy Chocolate Cupcake ($3)");

        Button strawberryBtn =
                new Button("Buy Strawberry Cupcake ($3)");

        // 🏠 Back button
        Button backBtn =
                new Button("Back Home");

        // 🌹 Buy Roses
        rosesBtn.setOnAction(e -> {

            if (user.spendMoney(15)) {

                user.addRoses();
            }

            show();
        });

        // 🌸 Buy Lilies
        liliesBtn.setOnAction(e -> {

            if (user.spendMoney(15)) {

                user.addLilies();
            }

            show();
        });

        // 🌻 Buy Sunflowers
        sunflowerBtn.setOnAction(e -> {

            if (user.spendMoney(15)) {

                user.addSunflowers();
            }

            show();
        });

        // 🌼 Buy Daisies
        daisiesBtn.setOnAction(e -> {

            if (user.spendMoney(15)) {

                user.addDaisies();
            }

            show();
        });

        // 🍫 Buy Chocolate
        chocolateBtn.setOnAction(e -> {

            if (user.spendMoney(5)) {

                user.addChocolate();
            }

            show();
        });

        // 🧁 Buy Vanilla Cupcake
        vanillaBtn.setOnAction(e -> {

            if (user.spendMoney(3)) {

                user.addVanillaCupcake();
            }

            show();
        });

        // 🍫 Buy Chocolate Cupcake
        chocolateCupcakeBtn.setOnAction(e -> {

            if (user.spendMoney(3)) {

                user.addChocolateCupcake();
            }

            show();
        });

        // 🍓 Buy Strawberry Cupcake
        strawberryBtn.setOnAction(e -> {

            if (user.spendMoney(3)) {

                user.addStrawberryCupcake();
            }

            show();
        });

        // 🏠 Back Home
        backBtn.setOnAction(e -> {

            new HomeScreen(stage, user).show();
        });

        // 🧱 Layout
        VBox layout = new VBox(
                10,

                moneyLabel,
                inventoryLabel,

                rosesBtn,
                liliesBtn,
                sunflowerBtn,
                daisiesBtn,

                chocolateBtn,

                vanillaBtn,
                chocolateCupcakeBtn,
                strawberryBtn,

                backBtn
        );

        layout.setStyle(
                "-fx-padding: 20;" +
                "-fx-alignment: center;" +
                "-fx-background-color: mistyrose;"
        );

        // 🎬 Scene
        Scene scene =
                new Scene(layout, 450, 650);

        stage.setScene(scene);

        stage.setTitle("Gift Store");

        stage.show();
    }
}