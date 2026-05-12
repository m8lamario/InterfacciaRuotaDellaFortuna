module game.ruotadellafortuna.ruotadellafortuna {
    requires javafx.controls;
    requires javafx.fxml;


    opens game.ruotadellafortuna.ruotadellafortuna to javafx.fxml;
    exports game.ruotadellafortuna.ruotadellafortuna;
    exports game.ruotadellafortuna.ruotadellafortuna.model;
    opens game.ruotadellafortuna.ruotadellafortuna.model to javafx.fxml;
    exports game.ruotadellafortuna.ruotadellafortuna.controller;
    opens game.ruotadellafortuna.ruotadellafortuna.controller to javafx.fxml;
}