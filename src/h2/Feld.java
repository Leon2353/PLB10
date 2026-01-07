package h2;

public class Feld {

	private boolean boese;

	private char direction;

	Feld(boolean boese, char direction) {

		this.setDirection(direction);
		this.setBoese(boese);

	}

	public char getDirection() {
		return direction;
	}

	public void setDirection(char direction) {
		this.direction = direction;
	}

	public boolean getBoese() {
		return boese;
	}

	public void setBoese(boolean boese) {
		this.boese = boese;
	}

}
