package com.game.model;

public class Board {
	private Position[] positions;
	private Player player1;
	private Player player2;
	
	public Board(Player passedPlayer1, Player passedPlayer2) {
		this.player1 = passedPlayer1;
		this.player2 = passedPlayer2;
		positions = new Position[12];
		
		positions[5] = new Semicircle();
		positions[11] = new Semicircle();
		
		for (int i = 0; i < 12; i++) {
			if (i != 5 && i != 11) {
				positions[i] = new Square();
				
				if (i >= 0 && i <= 4) {
					((Square) positions[i]).setSide(player1);
				} else {
					((Square) positions[i]).setSide(player2);
				}
			}
			
			positions[i].setAdjClockwise(positions[(i+1) % 12]);
			positions[i].setAdjCClockwise(positions[(i-1+12) % 12]);
			
			// IF GET NULL POINTER EXCP MOVE THESE ADD TO SEPARATE LOOP
		}
	}

	public Position getPositionsAt(int idx) {
		return positions[idx];
	}

	public Player getPlayer1() {
		return player1;
	}

	public void setPlayer1(Player player1) {
		this.player1 = player1;
	}

	public Player getPlayer2() {
		return player2;
	}

	public void setPlayer2(Player player2) {
		this.player2 = player2;
	}

	public int getSmallGemNum(int modelIdx) {
		// TODO Auto-generated method stub
		return 0;
	}

	public boolean isPlayer1Square(int modelIdx) {
		if ( ((Square) positions[modelIdx]).getSide() == this.player1) {
			return true;
		} else {
			return false;
		}
	}
	
	public boolean isPlayer2Square(int modelIdx) {
		if ( ((Square) positions[modelIdx]).getSide() == this.player2) {
			return true;
		} else {
			return false;
		}
	}
}
