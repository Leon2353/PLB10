package h1;

public class Grid {

	private Cell[][] gridArray;

	public Cell[][] getGridArray() {

		return gridArray;

	}

	public void setGridArray(Cell[][] gridArray) {

		this.gridArray = gridArray;

	}

	Grid(Cell[] cells, int gridRows, int gridCols) {

		Cell Current;

		this.gridArray = new Cell[gridRows][gridCols];

		for (int i = 0; i < gridRows; i++) {

			for (int z = 0; z < gridCols; z++) {

				Current = new Cell(i, z);

				if (cells != null) {

					for (Cell element : cells) {

						if (element.getIndexRow() == i && element.getIndexCol() == z) {
							Current.setAlive(true);
							break;
						}
						
					}
					
				}

				gridArray[i][z] = Current;

			}

		}

		for (int i = 0; i < gridRows; i++) {

			for (int z = 0; z < gridCols; z++) {

				Current = gridArray[i][z];

				Current.countLivingNeighbors(gridArray);

				gridArray[i][z] = Current;

			}

		}

	}

	public void computeNextGen() {

		Cell[][] gridArray = getGridArray();

		for (int i = 0; i < gridArray.length; i++) {

			for (int z = 0; z < gridArray[i].length; z++) {

				gridArray[i][z].countLivingNeighbors(gridArray);

			}

		}

		for (int i = 0; i < gridArray.length; i++) {

			for (int z = 0; z < gridArray[i].length; z++) {

				if (gridArray[i][z].getIsAliveNextGen() == true) {

					gridArray[i][z].setAlive(true);

				}

				if (gridArray[i][z].getIsAliveNextGen() == false) {

					gridArray[i][z].setAlive(false);

				}

			}

		}

		for (int i = 0; i < gridArray.length; i++) {

			for (int z = 0; z < gridArray[i].length; z++) {

				gridArray[i][z].countLivingNeighbors(gridArray);

			}

		}

	}

	public void computeGeneration(int n) {

		if (n == 0 || n < 0) {

			return;

		}

		for (int i = 0; i < n; i++) {

			computeNextGen();

		}

	}

}
