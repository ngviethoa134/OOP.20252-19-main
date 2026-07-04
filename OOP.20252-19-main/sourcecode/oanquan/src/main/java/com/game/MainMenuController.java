package com.game;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;

public class MainMenuController {
    @FXML void handlePlayGame(ActionEvent event) { // 
        Main.setRoot("PlayerSetName.fxml"); 
    }
    @FXML void handleShowHelp(ActionEvent event) { // 
        Main.setRoot("HelpScreen.fxml");
    }
    @FXML void handleExit(ActionEvent event) { // 
        System.exit(0);
    }
}