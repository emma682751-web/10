package h1;

public class Cell {
	private int indexRow, indexCol, numLivingNeighbors;
	private boolean alive, isAliveNextGen;
	
	public Cell(int indexRow, int indexCol, boolean alive) {
		this.indexRow = indexRow;
		this.indexCol = indexCol;
		this.alive = alive;
	}
	public Cell(int indexRow, int indexCol) {
		this.indexRow = indexRow;
		this.indexCol = indexCol;
	}
	
	public void countLivingNeighbors(Cell[][] gridArray) {
		int n = 0;
		
		for(int i = this.indexRow - 1; i < this.indexRow + 2; i++) {
			for(int j = this.indexCol - 1; j < this.indexCol + 2; j++) {
				if (i >= 0 && j >= 0 && i < gridArray.length && j < gridArray[i].length) {
					if(gridArray[i][j].isAlive()) {
						n++;
					}
				}
			}
		}
		
		if(this.alive) {
			n--;
		}
		
		setNumLivingNeighbors(n);
		this.decideNextStatus();
	}
	
	private void decideNextStatus() {
		switch(numLivingNeighbors) {
		case 2:
			if(alive) {
				isAliveNextGen = true;
			} else {
				isAliveNextGen = false;
			}
			break;
		case 3:
			isAliveNextGen = true;
			break;
		default: 
			isAliveNextGen = false;	
		}
	}
	
	public int getIndexRow() {
		return indexRow;
	}
	public void setIndexRow(int indexRow) {
		this.indexRow = indexRow;
	}
	public int getIndexCol() {
		return indexCol;
	}
	public void setIndexCol(int indexCol) {
		this.indexCol = indexCol;
	}
	public int getNumLivingNeighbors() {
		return numLivingNeighbors;
	}
	public void setNumLivingNeighbors(int numLivingNeighbors) {
		this.numLivingNeighbors = numLivingNeighbors;
	}
	public boolean isAlive() {
		return alive;
	}
	public void setAlive(boolean alive) {
		this.alive = alive;
	}
	public boolean isAliveNextGen() {
		return isAliveNextGen;
	}
	public void setAliveNextGen(boolean isAliveNextGen) {
		this.isAliveNextGen = isAliveNextGen;
	}
	
	
}
