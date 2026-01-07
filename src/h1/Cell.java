package h1;

public class Cell {

	private int indexRow;
	private int indexCol;

	private boolean alive;

	private int numLivingNeighbors;

	private boolean isAliveNextGen;

	public int getIndexRow() {

		return indexRow;

	}

	public int getIndexCol() {

		return indexCol;

	}

	public boolean getAlive() {

		return alive;

	}

	public int getNumLivingNeighbors() {

		return numLivingNeighbors;

	}

	public boolean getIsAliveNextGen() {

		return isAliveNextGen;

	}

	public void setIndexRow(int indexRow) {

		this.indexRow = indexRow;

	}

	public void setIndexCol(int indexCol) {

		this.indexCol = indexCol;

	}

	public void setAlive(boolean alive) {

		this.alive = alive;

	}

	public void setNumLivingNeighbors(int numLivingNeighbors) {

		this.numLivingNeighbors = numLivingNeighbors;

	}

	public void setIsAliveNextGen(boolean isAliveNextGen) {

		this.isAliveNextGen = isAliveNextGen;

	}

	Cell(int indexRow, int indexCol, boolean alive) {

		this.indexRow = indexRow;
		this.indexCol = indexCol;
		this.alive = alive;

	}

	Cell(int indexRow, int indexCol) {

		this.indexRow = indexRow;
		this.indexCol = indexCol;

	}

	public void countLivingNeighbors(Cell[][] gridArray) {

		Cell Neighbor;
		numLivingNeighbors = 0;

		for (int i = indexRow - 1; i <= indexRow + 1; i++) {
			
			if (i < 0 || i >= gridArray.length) {
				
				continue;
				
			}

			for (int z = indexCol - 1; z <= indexCol + 1; z++) {
				
				if (z < 0 || z >= gridArray[i].length) {
					
					continue;
					
				}
				
				if (i == indexRow && z == indexCol) {
					
					continue;
					
				}


				Neighbor = gridArray[i][z];

				if (Neighbor.alive == true) {

					numLivingNeighbors++;

				}
				
				gridArray[i][z] = Neighbor;

			}

		}
		
		decideNextStatus();

	}

	private void decideNextStatus() {

		if (alive == true && (numLivingNeighbors == 2 || numLivingNeighbors == 3)) {

			isAliveNextGen = true;

		}

		else if (alive == false && numLivingNeighbors == 3) {

			isAliveNextGen = true;

		}
		
		else {
			
			isAliveNextGen = false;
			
		}

	}

}
