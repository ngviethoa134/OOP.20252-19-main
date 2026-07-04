package com.game.model;

import javafx.beans.binding.Bindings;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;

public class Player {
	private String name;
	private IntegerProperty currentScoreProperty;
	private IntegerProperty smallGemsNumProperty;
	private IntegerProperty bigGemsNumProperty;
	
	public Player() {
		this.smallGemsNumProperty = new SimpleIntegerProperty(0);
		this.bigGemsNumProperty = new SimpleIntegerProperty(0);
		this.currentScoreProperty = new SimpleIntegerProperty(0);
		
		this.currentScoreProperty
			.bind(Bindings.add(this.smallGemsNumProperty, Bindings.multiply(this.bigGemsNumProperty, 5)));
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public IntegerProperty getCurrentScoreProperty() {
		return currentScoreProperty;
	}

	public IntegerProperty getSmallGemsNumProperty() {
		return smallGemsNumProperty;
	}

	public IntegerProperty getBigGemsNumProperty() {
		return bigGemsNumProperty;
	}
	
//	public Player(String passedName) {
//		this.name = passedName;
//		
//		this.smallGemsNumProperty.set(0);
//		this.bigGemsNumProperty.set(0);
//		
//		this.currentScoreProperty.bind(Bindings.add(smallGemsNumProperty, Bindings.multiply(bigGemsNumProperty, 5)));
//	}
}
