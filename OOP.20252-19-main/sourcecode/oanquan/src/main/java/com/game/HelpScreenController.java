package com.game;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;

public class HelpScreenController {
    @FXML void handleBackFromHelp(ActionEvent event) { // [cite: 34]
        Main.setRoot("MainMenu.fxml");
    }
}