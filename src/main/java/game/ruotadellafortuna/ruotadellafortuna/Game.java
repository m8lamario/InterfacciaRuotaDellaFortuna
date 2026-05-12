package game.ruotadellafortuna.ruotadellafortuna;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class Game extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(Game.class.getResource("InserimentoGiocatori.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 350, true);
        stage.setTitle("Inserimento Giocatori");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}