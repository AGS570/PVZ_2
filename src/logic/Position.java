package logic;

import java.util.ArrayList;

import Exceptions.InvalidPositionException;
import view.Messages;

public class Position {

	private int row;
	private int col;
	public Position(int row, int col) {
		// TODO Auto-generated constructor stub
		this.row = row;
		this.col= col;
	}
	
	/*public static Position create(int r, int c) throws InvalidPositionException{
		Position p = new Position(r,c);
		if(!p.isValid()) {
			throw new InvalidPositionException(Messages.INVALID_POSITION);
		}
		return p;
	}*/
	
	public void validate()throws InvalidPositionException {
		if(!this.isValid()) {
			throw new InvalidPositionException(Messages.INVALID_POSITION);
		}
	}
	
	public String toString() {
		return "("+row + "," + col+")";
	}

 
    public boolean isValid(int r, int c) {
    	if(this.row < r && this.row >= 0 && this.col < c && this.col >=0) return true;
    	return false;
    }


	public boolean inBoard() {

		return this.row >= 0 && this.row < GameWorld.NUM_ROWS && this.col >= 0 && this.col < GameWorld.NUM_COLS;
	}
	
	public Position newPosition() {
		int col = this.col-1;
		int row = this.row;
		
		return new Position(row,col);
	}
	
	public boolean isInPosition(Position np) {
		return this.isEqual(np);
	}
	
	public boolean isEqual(Position np) {
		return this.row  == np.row && this.col == np.col;
	}
	
	public boolean isInRow(Position np) {
		if(np.row == this.row)return true;
			
		return false;
	}

	public boolean ReachedHome() {
		// TODO Auto-generated method stub
		return this.col == 0;
	}

	public boolean isValid() {
		// TODO Auto-generated method stub
		return this.inBoard() ;
	}

	public ArrayList<Position> targetPosition() {
		
		ArrayList<Position> lp= new ArrayList<Position>();
		
		for (int i = -1; i <= 1; i++) {
	        for (int j = -1; j <= 1; j++) {

	            if (i != 0 || j != 0) {
	               lp.add(new Position(this.row+i,this.col+j));
	            }
	        }
	    }
		return lp;
	}
	/// -----------------------------------------------------
	// Convierte dos textos en una Position
	public static Position parse(String row, String col) {
	    return new Position(Integer.parseInt(row), Integer.parseInt(col));
	}

	// Igual que parse, pero además comprueba que esté dentro del tablero
	public static Position create(String row, String col) throws InvalidPositionException {
	    Position p = parse(row, col);
	    p.validate();
	    return p;
	}

	// Mete la fila y la columna en un mensaje
	public String posToString(String template) {
	    return template.formatted(row, col);
	} 
	
}
