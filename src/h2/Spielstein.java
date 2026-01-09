package h2;

public class Spielstein {
	private int currentRow, currentCol;
	private Spielbrett brett;
	
	public Spielstein(Spielbrett brett, int indexRow, int indexCol) {
		this.brett = brett;
		this.currentRow = indexRow;
		this.currentCol = indexCol;
	}
	
	private boolean movesOut() {
		int dim = this.brett.getDim();
		char direction = this.brett.getBrett()[this.currentRow][this.currentCol].getDirection();
		boolean movesOut = false;
		
		if(this.currentRow == 0 && direction == 'U') {
			movesOut = true;
		}
		
		if(this.currentRow == (dim - 1) && direction == 'D') {
			movesOut = true;
		}
		
		if(this.currentCol == 0 && direction == 'L') {
			movesOut = true;
		}
		
		if(this.currentCol == (dim - 1) && direction == 'R') {
			movesOut = true;
		}
		
		return movesOut;
	}
	
	public void go(int n) {
		for(int i = 0; i < n; i++) {
			boolean boese = this.brett.getBrett()[this.currentRow][this.currentCol].isBoese();
			char direction = this.brett.getBrett()[this.currentRow][this.currentCol].getDirection();
		
			if(boese == false && movesOut() == false) {
				switch(direction) {
				case 'U':
					this.currentRow--;
					break;
				case 'D':
					this.currentRow++;
					break;
				case 'L':
					this.currentCol--;
					break;
				case 'R':
					this.currentCol++;
					break;
					}
			} 
		}
	}
	
	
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
}
