package command;

import Exceptions.CommandExecuteException;
import Exceptions.CommandParseException;
import Exceptions.NotCatchablePositionException;
import logic.GameModel;
import view.GameView;
import view.Messages;
import logic.Position;

public class CatchCommand extends Command{

	private Position pos;
	public CatchCommand() {
		this.name = Messages.COMMAND_CATCH_NAME;
		this.shortcut = Messages.COMMAND_CATCH_SHORTCUT;
		this.details = Messages.COMMAND_CATCH_DETAILS;
		this.help = Messages.COMMAND_CATCH_HELP;
	}
	public CatchCommand(Position pos) {
		// TODO Auto-generated constructor stub
		this.name = Messages.COMMAND_CATCH_NAME;
		this.shortcut = Messages.COMMAND_CATCH_SHORTCUT;
		this.details = Messages.COMMAND_CATCH_DETAILS;
		this.help = Messages.COMMAND_CATCH_HELP;
		this.pos = pos;
	}
	@Override
	public boolean matchCommand(String s) {
		return this.name.equals(s) || this.shortcut.equals(s);
	}

	@Override
	public Command create(String[] commandWords) throws CommandParseException {
		if (commandWords.length == 0 || commandWords.length < 3) {
		    throw new CommandParseException(Messages.COMMAND_INCORRECT_PARAMETER_NUMBER);
		}
		try {
		    return new CatchCommand(Position.parse(commandWords[2], commandWords[1]));
		} catch (NumberFormatException nfe) {
		    throw new CommandParseException(nfe.getMessage(), nfe);
		}
	}

	@Override
	public void execute(GameModel game, GameView view) throws CommandExecuteException {
		try {
			game.catchSun(pos);
			view.showGame();
		} catch (NotCatchablePositionException ncipe) {
			throw new CommandExecuteException(ncipe.getMessage(), ncipe);
		}
	}
	
	
}
