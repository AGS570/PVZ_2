package command;

import java.util.Arrays;
import java.util.List;

import Exceptions.CommandExecuteException;
import Exceptions.CommandParseException;
import logic.GameModel;
import view.GameView;
import view.Messages;

public abstract class Command {

	  
	  //...
	protected String name = "";
	protected String shortcut = "";
	protected String details = "";
	protected String help = "";
	  //...

	
	

	  public abstract boolean matchCommand(String s);

	  public Command create(String[] commandWords) throws CommandParseException{

		  	if( commandWords == null || commandWords.length == 0 )throw new CommandParseException(Messages.COMMAND_PARAMETERS_MISSING);
			/*if (commandWords.length != 1) {
			    throw new CommandParseException(Messages.COMMAND_INCORRECT_PARAMETER_NUMBER);
			}*/
			return this;
			
		}

	  public abstract void execute(GameModel game, GameView view) throws CommandExecuteException;

	  public Object getDetails() {

		return details;
	  }

	  public Object getHelp() {

		return help;
	  }
	  

	  
	  
}


