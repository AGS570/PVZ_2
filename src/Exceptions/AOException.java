package Exceptions;

public class AOException extends Exception{

	public AOException () {super();}
	public AOException(String message){ super(message) ;}
	public AOException(String message, Throwable cause){
		super(message, cause);
		}
	public AOException(Throwable cause){ super(cause); }
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
}
