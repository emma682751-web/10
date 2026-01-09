package h1;

public class Grid {
	private Cell[][] gridArray;
	
	public Grid(Cell[] cells, int gridRows, int gridCols) {
		this.gridArray = new Cell[gridRows][gridCols];
		
		for(int i = 0; i < gridRows; i++) {
			for(int j = 0; j < gridCols; j++) {
				this.gridArray[i][j] = new Cell(i, j, false);
				for(int k = 0; k < cells.length; k++) {
					if(cells[k].getIndexRow() == i && cells[k].getIndexCol() == j) {
						this.gridArray[i][j].setAlive(true);
					}
				}
			}
		}
	}
	
	public void computeNextGen() {
		for(int i = 0; i < this.gridArray.length; i++) {
			for(int j = 0; j < this.gridArray[i].length; j++) {
				this.gridArray[i][j].countLivingNeighbors(this.getGridArray());
			}
		}
		
		for(int i = 0; i < this.gridArray.length; i++) {
			for(int j = 0; j < this.gridArray[i].length; j++) {
				this.gridArray[i][j].setAlive(this.gridArray[i][j].isAliveNextGen());
			}
		}
	}
	
	public void computeGeneration(int n) {
		for(int i = 0; i < n; i++) {
			computeNextGen();
		}
	}
	
	public void setGridArray(Cell[][] gridArray) {
		this.gridArray = gridArray;
	}
	
	public Cell[][] getGridArray(){
		return this.gridArray;
	}
}
