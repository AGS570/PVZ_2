package Exceptions;

public class RecordException extends GameException{
	public RecordException () {super();}
	public RecordException(String message){ super(message) ;}
	public RecordException(String message, Throwable cause){
		super(message, cause);
		}
	public RecordException(Throwable cause){ super(cause); }
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

}
