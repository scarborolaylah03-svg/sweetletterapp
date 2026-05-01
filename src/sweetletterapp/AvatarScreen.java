package sweetletterapp;

import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.*;
import javafx.stage.Stage;

public class AvatarScreen {

    private Stage stage;
    private Avatar avatar;
    private User user;

    public AvatarScreen(Stage stage, Avatar avatar, User user) {
        this.stage = stage;
        this.avatar = avatar;
        this.user = user;
    }

    public void show() {

        // 🎭 Preview Shapes (stick figure)
        Circle head = new Circle(30, Color.BEIGE);

        Rectangle body = new Rectangle(20, 80);
        body.setFill(Color.PINK);

        Rectangle leftLeg = new Rectangle(10, 40);
        Rectangle rightLeg = new Rectangle(10, 40);

        leftLeg.setFill(Color.BLACK);
        rightLeg.setFill(Color.BLACK);

        VBox legs = new VBox(5, leftLeg, rightLeg);
        legs.setStyle("-fx-alignment: center;");

        VBox figure = new VBox(5, head, body, legs);
        figure.setStyle("-fx-alignment: center;");

        // 🎨 Gender selection
        ComboBox<String> genderBox = new ComboBox<>();
        genderBox.getItems().addAll("Female", "Male");
        genderBox.setValue("Female");

        // 💇 Hair styles
        ComboBox<String> hairStyleBox = new ComboBox<>();
        hairStyleBox.getItems().addAll("Short", "Long");
        hairStyleBox.setValue("Long");

        // 🎨 Hair colors
        ComboBox<String> hairColorBox = new ComboBox<>();
        hairColorBox.getItems().addAll("Red", "Black", "Brown", "Yellow");
        hairColorBox.setValue("Black");

        // 👕 Outfit colors
        ComboBox<String> outfitColorBox = new ComboBox<>();
        outfitColorBox.getItems().addAll("Pink", "Blue", "Green", "Purple");
        outfitColorBox.setValue("Pink");

        // 🎯 Update preview logic
        Runnable updateAvatar = () -> {

            String gender = genderBox.getValue();
            String hairStyle = hairStyleBox.getValue();
            String hairColor = hairColorBox.getValue();
            String outfitColor = outfitColorBox.getValue();

            // Hair color
            head.setStroke(getColor(hairColor));
            head.setStrokeWidth(6);

            // Hair style effect
            if (hairStyle.equals("Long")) {
                head.setRadius(35);
            }
            else {
                head.setRadius(30);
            }

            // Female avatar
            if (gender.equals("Female")) {

                body.setWidth(40);
                body.setHeight(80);

                body.setFill(getColor(outfitColor));

                leftLeg.setFill(Color.PINK);
                rightLeg.setFill(Color.PINK);
            }

            // Male avatar
            else {

                body.setWidth(30);
                body.setHeight(80);

                body.setFill(getColor(outfitColor));

                leftLeg.setFill(Color.BLUE);
                rightLeg.setFill(Color.BLUE);
            }
        };

        // 🎯 Event triggers
        genderBox.setOnAction(e -> updateAvatar.run());
        hairStyleBox.setOnAction(e -> updateAvatar.run());
        hairColorBox.setOnAction(e -> updateAvatar.run());
        outfitColorBox.setOnAction(e -> updateAvatar.run());

        // Run once initially
        updateAvatar.run();

        // 💾 Save button
        Button saveBtn = new Button("Save Avatar");

        saveBtn.setOnAction(e -> {

            avatar.setGender(genderBox.getValue());
            avatar.setHairStyle(hairStyleBox.getValue());
            avatar.setHairColor(hairColorBox.getValue());
            avatar.setOutfitColor(outfitColorBox.getValue());

            user.setAvatar(avatar);

            System.out.println("Avatar saved!");

            // 🎮 Go directly to game hub
            new GameScreen(stage, user).show();
        });

        VBox layout = new VBox(10,
                new Label("Gender"), genderBox,
                new Label("Hair Style"), hairStyleBox,
                new Label("Hair Color"), hairColorBox,
                new Label("Outfit Color"), outfitColorBox,
                figure,
                saveBtn
        );

        layout.setStyle("-fx-padding: 20; -fx-alignment: center;");

        Scene scene = new Scene(layout, 400, 550);

        stage.setScene(scene);
        stage.show();
    }

    // 🎨 Helper for color conversion
    private Color getColor(String colorName) {

        if (colorName == null)
            return Color.GRAY;

        switch (colorName) {

            case "Red":
                return Color.RED;

            case "Black":
                return Color.BLACK;

            case "Brown":
                return Color.BROWN;

            case "Yellow":
                return Color.YELLOW;

            case "Pink":
                return Color.PINK;

            case "Blue":
                return Color.BLUE;

            case "Green":
                return Color.GREEN;

            case "Purple":
                return Color.PURPLE;

            default:
                return Color.GRAY;
        }
    }
}