package command;

import java.util.Arrays;
import java.util.List;

import Exceptions.CommandExecuteException;
import Exceptions.CommandParseException;
import logic.GameModel;
import logic.gameobjects.zombies.BucketHeadZombie;
import logic.gameobjects.zombies.CommonZombie;
import logic.gameobjects.zombies.ExplosiveZombie;
import logic.gameobjects.zombies.SportyZombie;
import logic.gameobjects.zombies.Zombie;
import view.GameView;
import view.Messages;


public class HelpCommand extends Command {
	
	
	  public HelpCommand() {
		this.name = Messages.COMMAND_HELP_NAME;
		this.shortcut = Messages.COMMAND_HELP_SHORTCUT;
		this.details = Messages.COMMAND_HELP_DETAILS;
		this.help =  Messages.COMMAND_HELP_HELP;
	  }
	  

	@Override
	public boolean matchCommand(String s) {
		// TODO Auto-generated method stub
		return this.name.equals(s) || this.shortcut.equals(s);
	}


	
	
	
	/*@Override
	public void execute(GameModel game, GameView view) throws CommandExecuteException{

	    StringBuilder result = new StringBuilder();
	    result.append(Messages.HELP_AVAILABLE_COMMANDS + "\n");
	    for (Command command : CommandFactory.AVAILABLE_COMMANDS) {
	        result.append(command.getDetails())
	              .append(": ")
	              .append(command.getHelp())
	              .append(Messages.LINE_SEPARATOR);
	    }

	    view.showMessage(result.toString());
	}
	
*/
	@Override
	public void execute(GameModel game, GameView view) throws CommandExecuteException {
	    StringBuilder result = new StringBuilder();

	    result.append(Messages.HELP_AVAILABLE_COMMANDS)
	    .append(Messages.LINE_SEPARATOR);

	    boolean first = true;

	    for (Command command : CommandFactory.AVAILABLE_COMMANDS) {
	        if (!first) {
	            result
	                  .append(Messages.LINE_SEPARATOR);
	        }

	        result.append(command.getDetails())
	              .append(": ")
	              .append(command.getHelp());

	        first = false;
	    }

	    view.showMessage(result.toString());
	}
	
	}
