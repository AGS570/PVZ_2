package Exceptions;

public class OPException extends GameException {

	public OPException () {super();}
	public OPException(String message){ super(message) ;}
	public OPException(String message, Throwable cause){
		super(message, cause);
		}
	public OPException(Throwable cause){ super(cause); }
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;


}
