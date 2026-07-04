package com.game.model;

public class Model {
	private Player player1;
	private Player player2;
	private Board board;
	private GameManager gameManager;
	
	public Model() {
		this.player1 = new Player();
		this.player2 = new Player();
		this.gameManager = new GameManager();
	}
		
	public void setPlayer1(Player player1) {
		this.player1 = player1;
	}

	public void setPlayer2(Player player2) {
		this.player2 = player2;
	}

	public Player getPlayer1() {
		return player1;
	}

	public Player getPlayer2() {
		return player2;
	}

	public Board getBoard() {
		if (board == null) {
			this.board = new Board(player1, player2);
		}
		return board;
	}

	public GameManager getGameManager() {
		return gameManager;
	}

	public void setGameManager(GameManager gameManager) {
		this.gameManager = gameManager;
	}
	
}
