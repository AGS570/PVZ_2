package command;

import Exceptions.CommandExecuteException;
import Exceptions.CommandParseException;
import Exceptions.NotCatchablePositionException;
import logic.GameModel;
import view.GameView;
import view.Messages;

public class CatchCommand extends Command{

	private String[] commandWords;
	public CatchCommand() {
		this.name = Messages.COMMAND_CATCH_NAME;
		this.shortcut = Messages.COMMAND_CATCH_SHORTCUT;
		this.details = Messages.COMMAND_CATCH_DETAILS;
		this.help = Messages.COMMAND_CATCH_HELP;
	}
	public CatchCommand(String[] commandWords) {
		// TODO Auto-generated constructor stub
		this.name = Messages.COMMAND_CATCH_NAME;
		this.shortcut = Messages.COMMAND_ADD_PLANT_CHEAT_SHORTCUT;
		this.details = Messages.COMMAND_CATCH_DETAILS;
		this.help = Messages.COMMAND_CATCH_HELP;
		this.commandWords = commandWords;
	}
	@Override
	public boolean matchCommand(String s) {
		return this.name.equals(s) || this.shortcut.equals(s);
	}

	@Override
	public Command create(String[] commandWords) throws CommandParseException{
		if (commandWords.length == 0 || commandWords.length < 3) {
		    throw new CommandParseException(Messages.COMMAND_INCORRECT_PARAMETER_NUMBER);
		  }
		return new CatchCommand(commandWords);	
	}

	@Override
	public void execute(GameModel game, GameView view) throws CommandExecuteException{
		try {
			
			int col = Integer.parseInt(commandWords[1]);
			int row = Integer.parseInt(commandWords[2]);

			String result = game.catchSun(col, row);
			if (!result.equalsIgnoreCase("ok")) {
				view.showError(result);
			}
		}catch(NotCatchablePositionException ncipe) {
			throw new CommandExecuteException(ncipe);
		}
	}
	@Override
	public boolean isCycleCommand() {
	    return false;
	}
	
}
