package com.game.model;

import javafx.application.Platform;
import javafx.beans.property.SimpleIntegerProperty;

public class GameManager {
	private Board currentBoard;
	private int currentPlayerTurn;
	
	private SimpleIntegerProperty sowingSquareIdxProperty;
	private SimpleIntegerProperty pickingUpSquareIdxProperty;
	private SimpleIntegerProperty capturingSquareIdxProperty;
	
	public Board getCurrentBoard() {
		return currentBoard;
	}

	public void setCurrentBoard(Board currentBoard) {
		this.currentBoard = currentBoard;
	}

	public GameManager() {
		sowingSquareIdxProperty = new SimpleIntegerProperty(-1);
		pickingUpSquareIdxProperty = new SimpleIntegerProperty(-1);
		capturingSquareIdxProperty = new SimpleIntegerProperty(-1);
		
		currentPlayerTurn = 1;
	}
	
	public void checkGameOver() {
		
	}

	public int getCurrentPlayerTurn() {
		return currentPlayerTurn;
	}
	
	private boolean isGameOver = false;
	private int winner = 0; // 0: none, 1: Player 1, 2: Player 2

	public boolean isGameOver() { return isGameOver; }
	public int getWinner() { return winner; }

	// all 3 action Property
	public SimpleIntegerProperty getSowingSquareIdxProperty() {
		return sowingSquareIdxProperty;
	}

	public SimpleIntegerProperty getPickingUpSquareIdxProperty() {
		return pickingUpSquareIdxProperty;
	}

	public SimpleIntegerProperty getCapturingSquareIdxProperty() {
		return capturingSquareIdxProperty;
	}

	public void makeMove(int selectedSquareIdx, int direction, Runnable onComplete) {
		System.out.println(((direction == 1) ? "CLW" : "C CLW") + " selected square " + selectedSquareIdx);
		new Thread(() -> {
			try {
				int initialHand = currentBoard.getPositionsAt(selectedSquareIdx).getSmallGemsProperty().get();

				Platform.runLater(() -> currentBoard.getPositionsAt(selectedSquareIdx).getSmallGemsProperty().set(0));
				
				int currentIdx = selectedSquareIdx;
				int hand = initialHand;

				while (hand > 0) {
					// --- Sowing gems ---
					while (hand > 0) {
						currentIdx = (currentIdx + direction + 12) % 12; // Circular movement by modulo
						
						final int updateIdx = currentIdx;
						final int currentGemsInSquare = currentBoard.getPositionsAt(updateIdx).getSmallGemsProperty().get();
						
						Platform.runLater(() -> sowingSquareIdxProperty.set(updateIdx));
						
						Platform.runLater(() -> currentBoard.getPositionsAt(updateIdx).getSmallGemsProperty().set(currentGemsInSquare + 1));
						hand--;

						// Delay 500ms after sowing a gem
						Thread.sleep(800);
						
						Platform.runLater(() -> sowingSquareIdxProperty.set(-1));
					}

					// Check next square after sowing the last gem
					int nextIdx = (currentIdx + direction + 12) % 12;
					int nextSquareGems = currentBoard.getPositionsAt(nextIdx).getSmallGemsProperty().get();

					if (nextSquareGems > 0 && nextIdx != 5 && nextIdx != 11) {
						// CASE A: Next square has gems and is NOT a "quan" square -> Pick up and continue
						hand = nextSquareGems;
						final int clearIdx = nextIdx;
						
						Platform.runLater(() -> pickingUpSquareIdxProperty.set(clearIdx));
						
						Thread.sleep(500); // little delay before actually picking this up
						
						Platform.runLater(() -> currentBoard.getPositionsAt(clearIdx).getSmallGemsProperty().set(0));
						currentIdx = nextIdx;
						
						// Delay 500ms before continue sowing
						Thread.sleep(1000);
						
						Platform.runLater(() -> pickingUpSquareIdxProperty.set(-1));

					} else if (nextSquareGems == 0) {
						// CASE B: Next square is EMPTY -> Potential Capture
						int targetIdx = (nextIdx + direction + 12) % 12;

						// Chain capture loop
						while (currentBoard.getPositionsAt(nextIdx).getSmallGemsProperty().get() == 0
								&& !((nextIdx == 5 && (((Semicircle) currentBoard.getPositionsAt(5)).getBigGemProperty().get()))
										|| (nextIdx == 11 && (((Semicircle) currentBoard.getPositionsAt(11)).getBigGemProperty().get()))
									)
								&& (currentBoard.getPositionsAt(targetIdx).getSmallGemsProperty().get() > 0
										|| (targetIdx == 5 && !(((Semicircle) currentBoard.getPositionsAt(5)).isEmpty()))
										|| (targetIdx == 11 && !(((Semicircle) currentBoard.getPositionsAt(11)).isEmpty()))
								   )
							  ) {
							
							// Get captured gems info in the background thread
							final int tIdx = targetIdx;
//							final int capturedGems = boardPositionsSmallNumProperties[targetIdx].get();
							final int capturedGems = currentBoard.getPositionsAt(targetIdx).getSmallGemsProperty().get();
							
							boolean capRight = false;
							boolean capLeft = false;
							int capBigGem = 0;

							if (targetIdx == 5 && ((Semicircle) currentBoard.getPositionsAt(5)).getBigGemProperty().get()) {
								capBigGem++;
								capRight = true;
							} else if (targetIdx == 11 && ((Semicircle) currentBoard.getPositionsAt(11)).getBigGemProperty().get()) {
								capBigGem++;
								capLeft = true;
							}

							final boolean finalCapRight = capRight;
							final boolean finalCapLeft = capLeft;
							final int finalCapturedBigGem = capBigGem;
							
							Platform.runLater(() -> capturingSquareIdxProperty.set(tIdx));
							Thread.sleep(500); // little delay before actually nom
							
							// Update UI: Add points and clear gems from the board
							Platform.runLater(() -> {
//								if (finalCapRight) mandarinRightProperty.set(false);
								if (finalCapRight) ((Semicircle) currentBoard.getPositionsAt(5)).getBigGemProperty().set(false);
//								if (finalCapLeft) mandarinLeftProperty.set(false);
								if (finalCapLeft) ((Semicircle) currentBoard.getPositionsAt(11)).getBigGemProperty().set(false);
								
//								boardPositionsSmallNumProperties[tIdx].set(0);
								currentBoard.getPositionsAt(tIdx).getSmallGemsProperty().set(0);

								if (currentPlayerTurn == 1) {
									int currentP1SmallGems = currentBoard.getPlayer1().getSmallGemsNumProperty().get();
									int currentP1BigGems = currentBoard.getPlayer1().getBigGemsNumProperty().get();
									currentBoard.getPlayer1().getSmallGemsNumProperty().set(currentP1SmallGems + capturedGems);
									currentBoard.getPlayer1().getBigGemsNumProperty().set(currentP1BigGems + finalCapturedBigGem);
								} else {
									int currentP2SmallGems = currentBoard.getPlayer2().getSmallGemsNumProperty().get();
									int currentP2BigGems = currentBoard.getPlayer2().getBigGemsNumProperty().get();
									currentBoard.getPlayer2().getSmallGemsNumProperty().set(currentP2SmallGems + capturedGems);
									currentBoard.getPlayer2().getBigGemsNumProperty().set(currentP2BigGems + finalCapturedBigGem);
								}
							});

							// Delay 700ms when capturing a square
							Thread.sleep(700);
							
							Platform.runLater(() -> capturingSquareIdxProperty.set(-1));

							// Move two steps forward to check for double capture
							nextIdx = (targetIdx + direction + 12) % 12;
							targetIdx = (nextIdx + direction + 12) % 12;
						}
						break; // Turn ends after capture
						
					} else {
						// CASE C: Next square is a Mandarin square (Quan) -> Turn ends
						break;
					}
				}

				Platform.runLater(() -> {
					// Switch turn (duh)
					switchTurn();

					// A check if the opponent's side is empty (provide gems if so)
					ensurePlayerHasGems();
					if (onComplete != null) {
						onComplete.run();
					}
				});

			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}).start();
	}
	
	public void switchTurn() {
		currentPlayerTurn = (currentPlayerTurn == 1) ? 2 : 1;
	}
	
	private void ensurePlayerHasGems() {
		// Determine current player's range
		int startIdx = (currentPlayerTurn == 1) ? 0 : 6;
		int endIdx = (currentPlayerTurn == 1) ? 4 : 10;

		// Check if their side is empty
		boolean sideIsEmpty = true;
		for (int i = startIdx; i <= endIdx; i++) {
			if (currentBoard.getPositionsAt(i).getSmallGemsProperty().get() > 0) {
				sideIsEmpty = false;
				break;
			}
		}

		// If side is empty, check if they can afford to use 5 gems
		if (sideIsEmpty) {
			if (currentPlayerTurn == 1) {
				int currentPlayer1SmallGems = currentBoard.getPlayer1().getSmallGemsNumProperty().get();
				if (currentPlayer1SmallGems >= 5) {
					currentBoard.getPlayer1().getSmallGemsNumProperty().set(currentPlayer1SmallGems - 5);
					for (int i = 0; i <= 4; i++)
						currentBoard.getPositionsAt(i).getSmallGemsProperty().set(1);
				} else {
					// BROKE: Player 1 cannot afford gems
					triggerGameOver(2); // Player 2 wins
				}
			} else {
				int currentPlayer2SmallGems = currentBoard.getPlayer2().getSmallGemsNumProperty().get();
				if (currentPlayer2SmallGems >= 5) {
					currentBoard.getPlayer2().getSmallGemsNumProperty().set(currentPlayer2SmallGems - 5);
					for (int i = 6; i <= 10; i++)
						currentBoard.getPositionsAt(i).getSmallGemsProperty().set(1);
				} else {
					// BROKE: Player 2 cannot afford gems
					triggerGameOver(1); // Player 1 wins
				}
			}
		}

		// Standard Game Over check: Both "quan" squares are empty
		if (currentBoard.getPositionsAt(5).getSmallGemsProperty().get() == 0
				&& currentBoard.getPositionsAt(11).getSmallGemsProperty().get() == 0
				&& !(((Semicircle) currentBoard.getPositionsAt(11)).getBigGemProperty().get())
				&& !(((Semicircle) currentBoard.getPositionsAt(5)).getBigGemProperty().get())
			) {
			// Collect remaining gems on the board for respective owners
			collectRemainingGems();

			if (currentBoard.getPlayer1().getCurrentScoreProperty().get() > currentBoard.getPlayer2().getCurrentScoreProperty().get())
				triggerGameOver(1);
			else if (currentBoard.getPlayer2().getCurrentScoreProperty().get() > currentBoard.getPlayer1().getCurrentScoreProperty().get())
				triggerGameOver(2);
			else
				triggerGameOver(0); // Draw
		}
	}
	
	private void triggerGameOver(int winnerNum) {
		this.isGameOver = true;
		this.winner = winnerNum;
	}
	
	private void collectRemainingGems() {
		// rule: When "quan" squares are gone, players take whatever is left on their
		// side
		for (int i = 0; i <= 4; i++) {
			int currentPlayer1SmallGems = currentBoard.getPlayer1().getSmallGemsNumProperty().get();
			currentBoard.getPlayer1().getSmallGemsNumProperty().set(currentPlayer1SmallGems + currentBoard.getPositionsAt(i).getSmallGemsProperty().get());
			currentBoard.getPositionsAt(i).getSmallGemsProperty().set(0);
		}
		for (int i = 6; i <= 10; i++) {
			int currentPlayer2SmallGems = currentBoard.getPlayer2().getSmallGemsNumProperty().get();
			currentBoard.getPlayer2().getSmallGemsNumProperty().set(currentPlayer2SmallGems + currentBoard.getPositionsAt(i).getSmallGemsProperty().get());
			currentBoard.getPositionsAt(i).getSmallGemsProperty().set(0);
		}
	}
}
