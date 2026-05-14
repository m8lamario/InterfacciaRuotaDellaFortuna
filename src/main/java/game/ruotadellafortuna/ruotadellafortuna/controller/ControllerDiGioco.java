package game.ruotadellafortuna.ruotadellafortuna.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class ControllerDiGioco {
    @FXML
    private Label NomeG1;
    @FXML
    private Label NomeG2;
    @FXML
    private Label NomeG3;
    private Label NomeGiocatore;
    private Label SoldiManche;
    private Label SoldiSalvadanaio;

    public void setNomi(String g1, String g2, String g3) {
        // Se le label sono state inizializzate dall'FXML, aggiorna immediatamente
        if (NomeG1 != null) NomeG1.setText(g1);
        if (NomeG2 != null) NomeG2.setText(g2);
        if (NomeG3 != null) NomeG3.setText(g3);
    }

    public Label getSoldiManche() {
        return SoldiManche;
    }

    public Label getSoldiSalvadanaio() {
        return SoldiSalvadanaio;
    }

    public Label getNomeGiocatore() {
        return NomeGiocatore;
    }

    public void setNomeGiocatore(Label nomeGiocatore) {
        NomeGiocatore = nomeGiocatore;
    }

    public void setSoldiManche(Label soldiManche) {
        SoldiManche = soldiManche;
    }

    public void setSoldiSalvadanaio(Label soldiSalvadanaio) {
        SoldiSalvadanaio = soldiSalvadanaio;
    }
}
