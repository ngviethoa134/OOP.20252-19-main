package com.game;

import java.util.ArrayList;
import java.util.List;

import com.game.model.Model;
import com.game.model.Semicircle;

import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.shape.Ellipse;

public class GameScreenController {
	@FXML
	private Label lblPlayer1Name;

	@FXML
	private Label lblPlayer2Name;

	@FXML
	private Label lblPlayer1Score;

	@FXML
	private Label lblPlayer2Score;

	@FXML
	private Label lblQuanLeft;

	@FXML
	private Label lblQuanRight;
	
	@FXML
	private Ellipse bigGemLeft;
	
	@FXML
	private Ellipse bigGemRight;

	@FXML
	private Button btnSquare0;
	@FXML
	private Button btnSquare1;
	@FXML
	private Button btnSquare2;
	@FXML
	private Button btnSquare3;
	@FXML
	private Button btnSquare4;
	@FXML
	private Button btnSquare6;
	@FXML
	private Button btnSquare7;
	@FXML
	private Button btnSquare8;
	@FXML
	private Button btnSquare9;
	@FXML
	private Button btnSquare10;

	@FXML
	private Button btnClwDir;
	@FXML
	private Button btnCClwDir;
	
	@FXML
	private Label bigGemNum1;
	
	@FXML
	private Label bigGemNum2;

	private List<Button> boardButtons;
	private int[] buttonModelIndices; 

	private Model gameModel;
	private int selectedSquareIdx = -1;

	public void setGameModel(Model currentModel) {
		this.gameModel = currentModel;

		initializeUIFromModel();
		initBoardState();
		disableLR();
	}

	@FXML
	public void initialize() {
		boardButtons = new ArrayList<>();

		boardButtons.add(btnSquare0);
		boardButtons.add(btnSquare1);
		boardButtons.add(btnSquare2);
		boardButtons.add(btnSquare3);
		boardButtons.add(btnSquare4);
		boardButtons.add(btnSquare6);
		boardButtons.add(btnSquare7);
		boardButtons.add(btnSquare8);
		boardButtons.add(btnSquare9);
		boardButtons.add(btnSquare10);

		buttonModelIndices = new int[] { 0, 1, 2, 3, 4, 6, 7, 8, 9, 10 };
	}

	private void initBoardState() {
		updateSquareSelection();
		
	}

	private void updateSquareSelection() {
		int currentPlayer = gameModel.getGameManager().getCurrentPlayerTurn();

		for (int i = 0; i < boardButtons.size(); i++) {
			Button aButton = boardButtons.get(i);
			int modelIdx = buttonModelIndices[i];
			boolean hasGem = gameModel.getBoard().getPositionsAt(modelIdx).getSmallGemsProperty().get() > 0;

			boolean enable = false;

			if (selectedSquareIdx == -1) {
				if (currentPlayer == 1) {
					enable = gameModel.getBoard().isPlayer1Square(modelIdx) && hasGem;
				} else {
					enable = gameModel.getBoard().isPlayer2Square(modelIdx) && hasGem;
				}
			}
			else {
				enable = (modelIdx == selectedSquareIdx);
			}

			aButton.setDisable(!enable);
		}
	}

	private void enableLR() {
		btnClwDir.setDisable(false);
		btnCClwDir.setDisable(false);
	}

	private void disableLR() {
		btnClwDir.setDisable(true);
		btnCClwDir.setDisable(true);
	}

	private void initializeUIFromModel() {
		lblPlayer1Score.textProperty().bind(new StringBinding() {
			{
				super.bind(gameModel.getBoard().getPlayer1().getCurrentScoreProperty());
			}
			@Override
			protected String computeValue() {
				return String.valueOf(gameModel.getBoard().getPlayer1().getCurrentScoreProperty().get());
			}
		});
		
		lblPlayer2Score.textProperty().bind(new StringBinding() {
			{
				super.bind(gameModel.getBoard().getPlayer2().getCurrentScoreProperty());
			}
			@Override
			protected String computeValue() {
				return String.valueOf(gameModel.getBoard().getPlayer2().getCurrentScoreProperty().get());
			}
		});
		
		bigGemNum1.textProperty().bind(new StringBinding() {
			{
				super.bind(gameModel.getBoard().getPlayer1().getBigGemsNumProperty());
			}
			@Override
			protected String computeValue() {
				return String.valueOf(gameModel.getBoard().getPlayer1().getBigGemsNumProperty().get());
			}
		});
		bigGemNum2.textProperty().bind(new StringBinding() {
			{
				super.bind(gameModel.getBoard().getPlayer2().getBigGemsNumProperty());
			}
			@Override
			protected String computeValue() {
				return String.valueOf(gameModel.getBoard().getPlayer2().getBigGemsNumProperty().get());
			}
		});
		
		bigGemLeft.visibleProperty().bind(((Semicircle) gameModel.getBoard().getPositionsAt(11)).getBigGemProperty());
		bigGemRight.visibleProperty().bind(((Semicircle) gameModel.getBoard().getPositionsAt(5)).getBigGemProperty());
		
//		lblQuanLeft.textProperty().bind(((Semicircle) gameModel.getBoard().getPositionsAt(11)).getBigGemProperty().asString());
		lblQuanLeft.textProperty().bind(gameModel.getBoard().getPositionsAt(11).getSmallGemsProperty().asString());
//		lblQuanRight.textProperty().bind(((Semicircle) gameModel.getBoard().getPositionsAt(5)).getBigGemProperty().asString());
		lblQuanRight.textProperty().bind(gameModel.getBoard().getPositionsAt(5).getSmallGemsProperty().asString());
		
		lblQuanLeft.styleProperty().bind(
			Bindings.when(gameModel.getGameManager().getCapturingSquareIdxProperty().isEqualTo(11))
				.then("-fx-font-size: 16pt; -fx-border-color: green;")
				.otherwise(Bindings.when(gameModel.getGameManager().getSowingSquareIdxProperty().isEqualTo(11))
					.then("-fx-font-size: 22pt; -fx-text-fill: red;")
					.otherwise("-fx-font-size: 16pt")
				)
		);
		
		lblQuanRight.styleProperty().bind(
			Bindings.when(gameModel.getGameManager().getCapturingSquareIdxProperty().isEqualTo(5))
				.then("-fx-font-size: 16pt; -fx-border-color: green;")
				.otherwise(Bindings.when(gameModel.getGameManager().getSowingSquareIdxProperty().isEqualTo(5))
					.then("-fx-font-size: 22pt; -fx-text-fill: red;")
					.otherwise("-fx-font-size: 16pt")
				)
		);

		for (int i = 0; i < boardButtons.size(); i++) {
			Button aButton = boardButtons.get(i);
			int modelIdx = buttonModelIndices[i];
			
			aButton.textProperty().bind(gameModel.getBoard().getPositionsAt(modelIdx).getSmallGemsProperty().asString());
			
			// would consider running formatter (eclipse) on these style bindings if it weren't so hard to read, but yeah, only 1 style applicable at 1 time
			aButton.styleProperty().bind(
				Bindings.when(gameModel.getGameManager().getCapturingSquareIdxProperty().isEqualTo(modelIdx))
					.then("-fx-font-size: 16pt; -fx-border-color: green;")
					.otherwise(Bindings.when(gameModel.getGameManager().getPickingUpSquareIdxProperty().isEqualTo(modelIdx))
						.then("-fx-font-size: 18pt; -fx-border-color: blue;")
						.otherwise(Bindings.when(gameModel.getGameManager().getSowingSquareIdxProperty().isEqualTo(modelIdx))
							.then("-fx-font-size: 22pt; -fx-text-fill: red;")
							.otherwise("-fx-font-size: 16pt")
							)
					)
			);

		}
	
		lblPlayer1Name.setText(gameModel.getBoard().getPlayer1().getName());
		lblPlayer2Name.setText(gameModel.getBoard().getPlayer2().getName());
	}

	@FXML
	void handleDirectionClw(ActionEvent event) {
		if (selectedSquareIdx != -1) {
			System.out.println("Player " + gameModel.getGameManager().getCurrentPlayerTurn() + " chose CLW from square " + selectedSquareIdx);int modelIdx = selectedSquareIdx;
			disableLR();
        
        // Gọi hàm và truyền finalizeMove vào dưới dạng callback
		    gameModel.getGameManager().makeMove(modelIdx, 1, () -> {
				finalizeMove();
			});
		}
	}
	@FXML
	void handleDirectionCClw(ActionEvent event) {
		if (selectedSquareIdx != -1) {
			System.out.println("Player " + gameModel.getGameManager().getCurrentPlayerTurn() + " chose C CLW from square " + selectedSquareIdx);
			int modelIdx = selectedSquareIdx;
			disableLR();
        
        // Gọi hàm và truyền finalizeMove vào dưới dạng callback
            gameModel.getGameManager().makeMove(modelIdx, -1, () -> {
				finalizeMove();
			});
		}
	}
	@FXML
	void handleSquareClick(ActionEvent event) {
		Button clickedButton = (Button) event.getSource();

		String fxId = clickedButton.getId();
		int modelIdx = Integer.parseInt(fxId.replace("btnSquare", ""));

		int currentPlayer = gameModel.getGameManager().getCurrentPlayerTurn();
		boolean isPlayerSquare = (currentPlayer == 1 && gameModel.getBoard().isPlayer1Square(modelIdx))
							  || (currentPlayer == 2 && gameModel.getBoard().isPlayer2Square(modelIdx));

		boolean hasGem = gameModel.getBoard().getPositionsAt(modelIdx).getSmallGemsProperty().get() > 0;

		if (isPlayerSquare && hasGem) {
			if(selectedSquareIdx == modelIdx){
				selectedSquareIdx = -1;
				disableLR();
				updateSquareSelection();
			}else{
				selectedSquareIdx = modelIdx;
				enableLR();
				updateSquareSelection();
			}
		}

	}

	@FXML
	void handleBackMenu(ActionEvent event) { //
		Main.setRoot("MainMenu.fxml");
	}

	private void finalizeMove() {
		selectedSquareIdx = -1;
		disableLR();
		updateSquareSelection(); 

		// Check if the move resulted in a Game Over (Bankruptcy or Board Cleared)
		if (gameModel.getGameManager().isGameOver()) {
			handleGameTermination();
		}
	}

	private void handleGameTermination() {
		int winner = gameModel.getGameManager().getWinner();
		String resultMsg;
		
		if (winner == 0) resultMsg = "It's a Draw!";
		else resultMsg = (winner == 1 ? gameModel.getBoard().getPlayer1().getName() : gameModel.getBoard().getPlayer2().getName()) + " Wins!";
		
		System.out.println("GAME OVER: " + resultMsg);
		
		// Switch to Game Over Screen
		Main.setRoot("GameOverScreen.fxml");
	}}