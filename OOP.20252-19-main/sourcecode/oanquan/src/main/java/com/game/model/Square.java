package com.game.model;

public class Square extends Position {
	private Player side;

	public Player getSide() {
		return side;
	}

	public void setSide(Player side) {
		this.side = side;
	}
	
	public Square() {
		super();
		this.getSmallGemsProperty().set(5);
	}
}
