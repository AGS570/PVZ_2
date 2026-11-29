package Exceptions;

public class InvalidPositionException extends GameException{

	public InvalidPositionException () {super();}
	public InvalidPositionException(String message){ super(message) ;}
	public InvalidPositionException(String message, Throwable cause){
		super(message, cause);
		}
	public InvalidPositionException(Throwable cause){ super(cause); }
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;


}
