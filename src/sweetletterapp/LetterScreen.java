package sweetletterapp;

import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class LetterScreen {

    private Stage stage;
    private User user;

    public LetterScreen(Stage stage, User user) {

        this.stage = stage;
        this.user = user;
    }

    public void show() {

        // 💌 Receiver
        TextField receiverField = new TextField();
        receiverField.setPromptText("Receiver");

        // 🎉 Occasion
        TextField occasionField = new TextField();
        occasionField.setPromptText("Occasion");

        // ✍ Message
        TextArea messageArea = new TextArea();
        messageArea.setPromptText("Write your sweet letter...");

        // 🎁 Gift selection
        ComboBox<String> giftBox = new ComboBox<>();

        // 🌹 Flowers
        if (user.getRoses() > 0)
            giftBox.getItems().add("Roses 🌹");

        if (user.getLilies() > 0)
            giftBox.getItems().add("Lilies 🌸");

        if (user.getSunflowers() > 0)
            giftBox.getItems().add("Sunflowers 🌻");

        if (user.getDaisies() > 0)
            giftBox.getItems().add("Daisies 🌼");

        // 🍫 Chocolate
        if (user.getChocolates() > 0)
            giftBox.getItems().add("Chocolate 🍫");

        // 🧁 Cupcakes
        if (user.getVanillaCupcakes() > 0)
            giftBox.getItems().add("Vanilla Cupcake 🧁");

        if (user.getChocolateCupcakes() > 0)
            giftBox.getItems().add("Chocolate Cupcake 🍫");

        if (user.getStrawberryCupcakes() > 0)
            giftBox.getItems().add("Strawberry Cupcake 🍓");

        // 📤 Send button
        Button sendBtn = new Button("Send Letter");

        sendBtn.setOnAction(e -> {

            String selectedGift = giftBox.getValue();

            String imagePath = "";

            // 🌸 Gift usage logic
            if (selectedGift != null) {

                // 🌹 Roses
                if (selectedGift.contains("Roses")) {

                    user.useRoses();

                    imagePath =
                        "/images/roses.png";
                }

                // 🌸 Lilies
                else if (selectedGift.contains("Lilies")) {

                    user.useLilies();

                    imagePath =
                        "/images/lilies.png";
                }

                // 🌻 Sunflowers
                else if (selectedGift.contains("Sunflowers")) {

                    user.useSunflowers();

                    imagePath =
                        "/images/sunflowers.png";
                }

                // 🌼 Daisies
                else if (selectedGift.contains("Daisies")) {

                    user.useDaisies();

                    imagePath =
                        "/images/daisies.png";
                }

                // 🧁 Vanilla cupcake
                else if (selectedGift.contains("Vanilla")) {

                    user.useVanillaCupcake();

                    imagePath =
                        "/images/vanillaCupcake.png";
                }

                // 🍫 Chocolate cupcake
                else if (selectedGift.contains("Chocolate Cupcake")) {

                    user.useChocolateCupcake();

                    imagePath =
                        "/images/chocolateCupcake.png";
                }

                // 🍓 Strawberry cupcake
                else if (selectedGift.contains("Strawberry")) {

                    user.useStrawberryCupcake();

                    imagePath =
                        "/images/strawberryCupcake.png";
                }

                // 🍫 Chocolate candy
                else if (selectedGift.equals("Chocolate 🍫")) {

                    user.useChocolate();

                    imagePath =
                        "/images/chocolate.png";
                }
            }

            // 🎁 Popup stage
            Stage popup = new Stage();

            VBox popupLayout = new VBox(15);

            popupLayout.setStyle(
                    "-fx-padding: 20;" +
                    "-fx-alignment: center;" +
                    "-fx-background-color: lavenderblush;"
            );

            Label successLabel =
                    new Label("Letter Sent Successfully!");

            // 🖼 Gift image
            ImageView giftImage = new ImageView();

            if (!imagePath.equals("")) {

                Image image =
                        new Image(
                                getClass().getResourceAsStream(imagePath)
                        );

                giftImage.setImage(image);

                giftImage.setFitHeight(200);

                giftImage.setPreserveRatio(true);
            }

            // 🏠 Return button
            Button homeBtn =
                    new Button("Return Home");

            homeBtn.setOnAction(event -> {

                popup.close();

                new HomeScreen(stage, user).show();
            });

            popupLayout.getChildren().addAll(
                    successLabel,
                    giftImage,
                    homeBtn
            );

            Scene popupScene =
                    new Scene(popupLayout, 350, 350);

            popup.setScene(popupScene);

            popup.setTitle("Gift Sent!");

            popup.show();
        });

        // 🧱 Layout
        VBox layout = new VBox(
                15,
                receiverField,
                occasionField,
                messageArea,
                new Label("Choose a Gift"),
                giftBox,
                sendBtn
        );

        layout.setStyle(
                "-fx-padding: 20;" +
                "-fx-alignment: center;" +
                "-fx-background-color: lavenderblush;"
        );

        // 🎬 Scene
        Scene scene = new Scene(layout, 450, 500);

        stage.setScene(scene);

        stage.setTitle("Write a Letter");

        stage.show();
    }
}