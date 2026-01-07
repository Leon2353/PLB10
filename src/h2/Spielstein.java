package h2;

public class Spielstein {

	private int currentRow;
	private int currentCol;

	private Spielbrett brett;

	public int getCurrentRow() {
		return currentRow;
	}

	public void setCurrentRow(int currentRow) {
		this.currentRow = currentRow;
	}

	public int getCurrentCol() {
		return currentCol;
	}

	public void setCurrentCol(int currentCol) {
		this.currentCol = currentCol;
	}

	public Spielbrett getBrett() {
		return brett;
	}

	public void setBrett(Spielbrett brett) {
		this.brett = brett;
	}

	Spielstein(Spielbrett brett, int indexRow, int indexCol) {

		this.setCurrentRow(indexRow);

		this.setCurrentCol(indexCol);

		this.setBrett(brett);

	}

	private boolean movesOut() {

		char z;

		z = getBrett().getBrett()[getCurrentRow()][getCurrentCol()].getDirection();

		if (z == 'U') {

			if ((getCurrentRow() - 1) < 0) {

				return true;

			}

		}
		if (z == 'D') {

			if ((getCurrentRow() + 1) > (getBrett().getDim() - 1)) {

				return true;

			}

		}
		if (z == 'L') {

			if ((getCurrentCol() - 1) < 0) {

				return true;

			}

		}
		if (z == 'R') {

			if ((getCurrentCol() + 1) > (getBrett().getDim() - 1)) {

				return true;

			}

		}

		return false;

	}

	public void go(int n) {

		for (int i = 0; i < n; i++) {

			char z;
			
			boolean b;

			z = getBrett().getBrett()[getCurrentRow()][getCurrentCol()].getDirection();
			
			b = getBrett().getBrett()[getCurrentRow()][getCurrentCol()].getBoese();

			if (z == 'U') {

				if (movesOut() == true || b == true) {

					continue;

				}

				setCurrentRow(getCurrentRow() - 1);

			}
			if (z == 'D') {

				if (movesOut() == true || b == true) {

					continue;

				}

				setCurrentRow(getCurrentRow() + 1);

			}
			if (z == 'L') {

				if (movesOut() == true || b == true) {

					continue;

				}

				setCurrentCol(getCurrentCol() - 1);

			}
			if (z == 'R') {

				if (movesOut() == true || b == true) {

					continue;

				}

				setCurrentCol(getCurrentCol() + 1);

			}

		}

	}

}
