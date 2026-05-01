module SweetLetterApp {
    requires javafx.controls;
    requires javafx.fxml;

    exports sweetletterapp;
    opens sweetletterapp to javafx.fxml, javafx.graphics;
}