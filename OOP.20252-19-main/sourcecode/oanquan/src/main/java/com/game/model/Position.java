package com.game.model;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;

public abstract class Position {
	private Position adjClockwise;
	private Position adjCClockwise;
	private IntegerProperty smallGemsProperty;
	
	public Position getAdjClockwise() {
		return adjClockwise;
	}
	public void setAdjClockwise(Position adjClockwise) {
		this.adjClockwise = adjClockwise;
	}
	public Position getAdjCClockwise() {
		return adjCClockwise;
	}
	public void setAdjCClockwise(Position adjCClockwise) {
		this.adjCClockwise = adjCClockwise;
	}
	public IntegerProperty getSmallGemsProperty() {
		return smallGemsProperty;
	}
	public void setSmallGemsProperty(IntegerProperty smallGemsProperty) {
		this.smallGemsProperty = smallGemsProperty;
	}
	
	public Position() {
		this.smallGemsProperty = new SimpleIntegerProperty(0);
	}
	
}
