package Exceptions;

public class NotEnoughSunCoinsException extends GameException{

	public NotEnoughSunCoinsException () {super();}
	public NotEnoughSunCoinsException(String message){ super(message) ;}
	public NotEnoughSunCoinsException(String message, Throwable cause){
		super(message, cause);
		}
	public NotEnoughSunCoinsException(Throwable cause){ super(cause); }
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;



}
