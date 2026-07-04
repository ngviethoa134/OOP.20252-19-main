package com.game;

import com.game.model.Model;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
public class GameOverScreenController {
//	@FXML
//	void handleSaveScore(ActionEvent event) {
//	    String time = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
//
//	    String result = time + " | "+ gameModel.getBoard().getPlayer1().getName() + ": " + gameModel.getPlayer1CurrentPts()+ " | "+ gameModel.getPlayer2Name() + ": " + gameModel.getPlayer2CurrentPts() + " | Winner: ";
//
//	    int winner = gameModel.getWinner();
//
//	    if (winner == 0) {
//	        result += "Draw";
//	    } else if (winner == 1) {
//	        result += gameModel.getPlayer1Name();
//	    } else {
//	        result += gameModel.getPlayer2Name();
//	    }
//
//	    try (FileWriter writer = new FileWriter("scores.txt", true)) {
//	        writer.write(result + System.lineSeparator());
//	        System.out.println("Saved score: " + result);
//	    } catch (IOException e) {
//	        e.printStackTrace();
//	    }
//	}
    @FXML void handleRestart(ActionEvent event) {
        Main.setRoot("PlayerSetName.fxml");
    }
    @FXML void handleExitGame(ActionEvent event) {
        Main.setRoot("MainMenu.fxml");
    }
    @FXML
    private Label lblWinnerName;

    @FXML
    private Label lblFinalScore;

    private Model gameModel;

    public void setGameModel(Model gameModel) {
        this.gameModel = gameModel;
        showFinalResult();
    }

    private void showFinalResult() {
        int winner = gameModel.getGameManager().getWinner();

        if (winner == 0) {
            lblWinnerName.setText("The result: Draw");
        } else if (winner == 1) {
            lblWinnerName.setText("The winner: " + gameModel.getBoard().getPlayer1().getName());
        } else {
            lblWinnerName.setText("The winner: " + gameModel.getBoard().getPlayer2().getName());
        }

        lblFinalScore.setText(
            "Final score: "+ gameModel.getBoard().getPlayer1().getName() + " = " + gameModel.getBoard().getPlayer1().getCurrentScoreProperty().get() + " | "+ gameModel.getBoard().getPlayer2().getName() + " = " + gameModel.getBoard().getPlayer2().getCurrentScoreProperty().get()
        );
    }}
