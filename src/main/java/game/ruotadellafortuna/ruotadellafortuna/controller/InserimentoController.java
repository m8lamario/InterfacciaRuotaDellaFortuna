package game.ruotadellafortuna.ruotadellafortuna.controller;

import game.ruotadellafortuna.ruotadellafortuna.Game;
import game.ruotadellafortuna.ruotadellafortuna.model.ListaGiocatori;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class InserimentoController {
    @FXML
    public TextField g1;
    public TextField g2;
    public TextField g3;
    public Button FormButton;
    @FXML
    protected void onFormButtonClick() {
        String giocatore1 = g1.getText();
        String giocatore2 = g2.getText();
        String giocatore3 = g3.getText();


        ListaGiocatori listaGiocatori = new ListaGiocatori();
        listaGiocatori.addGiocatore(giocatore1);
        listaGiocatori.addGiocatore(giocatore2);
        listaGiocatori.addGiocatore(giocatore3);

        System.out.println("Giocatori inseriti: " + listaGiocatori.getNomi());

        try {
            var x = Game.class.getResource("InterfacciaDiGioco.fxml");

            FXMLLoader loader = new FXMLLoader(x);
            Parent root = loader.load();

            ControllerDiGioco controller = loader.getController();
            controller.setNomi(giocatore1, giocatore2, giocatore3);

            // Prendo lo stage dalla scena del pulsante premuto e sovrascrivo la scena
            Stage stage = (Stage) FormButton.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();

            // Nota: non è necessario aprire una nuova Stage se si vuole solo cambiare la scena

        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}