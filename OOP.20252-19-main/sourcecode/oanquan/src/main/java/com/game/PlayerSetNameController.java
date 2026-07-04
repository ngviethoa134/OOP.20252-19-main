package com.game;

import com.game.model.Model;
import com.game.model.Player;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

public class PlayerSetNameController {

	@FXML
	private TextField txtPlayer2Name;

	@FXML
	private TextField txtPlayer1Name;

	@FXML
	private Button btnStartBoard;

	private Model currentModel;

	public void setCurrentModel(Model currentModel) {
		this.currentModel = currentModel;
	}

	@FXML
	void handleStartBoard(ActionEvent event) {
		String player1Name = txtPlayer1Name.getText().trim();
		String player2Name = txtPlayer2Name.getText().trim();

		// VALIDATION (thêm mới)
		if (player1Name.isEmpty() || player2Name.isEmpty() || player1Name.equals(player2Name)) {
			txtPlayer1Name.clear();
			txtPlayer2Name.clear();
			return; // Không cho sang GameScreen
		}

		
		Player player1 = new Player();
		Player player2 = new Player();
		
		player1.setName(player1Name);
		player2.setName(player2Name);

		currentModel.setPlayer1(player1);
		currentModel.setPlayer2(player2);
		
		currentModel.getGameManager().setCurrentBoard(currentModel.getBoard());

		Main.setRoot("GameScreen.fxml");
	}
}