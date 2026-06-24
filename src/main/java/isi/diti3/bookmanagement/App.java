package isi.diti3.bookmanagement;

import isi.diti3.bookmanagement.repositories.BookRepository;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/pages/login.fxml"));
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.setTitle("Login");
        stage.show();

    }
    public static void main(String[] args) {
        launch(args);
        BookRepository bookRepository = new BookRepository();
    }
}
