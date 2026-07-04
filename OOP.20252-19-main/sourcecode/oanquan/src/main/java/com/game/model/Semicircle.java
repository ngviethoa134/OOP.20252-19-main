package com.game.model;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;

public class Semicircle extends Position {
	private BooleanProperty bigGemProperty;

	public BooleanProperty getBigGemProperty() {
		return bigGemProperty;
	}

	public void setBigGemProperty(BooleanProperty bigGemProperty) {
		this.bigGemProperty = bigGemProperty;
	}
	
	public Semicircle() {
		super();
		this.bigGemProperty = new SimpleBooleanProperty(true);
	}
	
	public boolean isEmpty() {
		if (!this.bigGemProperty.get() && this.getSmallGemsProperty().get() == 0) {
			return true;
		} else {
			return false;
		}
	}
	
}
