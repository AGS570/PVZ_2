package Exceptions;

public class NotCatchablePositionException extends GameException{
	public NotCatchablePositionException () {super();}
	public NotCatchablePositionException(String message){ super(message) ;}
	public NotCatchablePositionException(String message, Throwable cause){
		super(message, cause);
		}
	public NotCatchablePositionException(Throwable cause){ super(cause); }
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

}
