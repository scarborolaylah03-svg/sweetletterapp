package sweetletterapp;

import javafx.application.Application;
import javafx.stage.Stage;

public class SweetLetterApp extends Application {

    @Override
    public void start(Stage stage) {

        // 👤 Create user
        User user = new User();

        // 🏠 Open home screen
        HomeScreen homeScreen = new HomeScreen(stage, user);
        homeScreen.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}