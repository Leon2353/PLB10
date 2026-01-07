package h2;

public class Spielbrett {
	
	private Feld[][] brett;
	
	private int dim;
	
	Spielbrett(int dim) {
		
		this.setDim(dim);
		
		this.setBrett(new Feld[dim][dim]);
		
	}

	public Feld[][] getBrett() {
		return brett;
	}

	public void setBrett(Feld[][] brett) {
		this.brett = brett;
	}

	public int getDim() {
		return dim;
	}

	public void setDim(int dim) {
		this.dim = dim;
	}

}
