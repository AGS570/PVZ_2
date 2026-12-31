package command;

import Exceptions.AOException;
import Exceptions.CommandExecuteException;
import Exceptions.RecordException;
import logic.GameModel;
import view.GameView;
import view.Messages;

public class ShowRecordCommand extends Command{

	public ShowRecordCommand() {
		this.name = Messages.COMMAND_RECORD_NAME;
		this.shortcut = Messages.COMMAND_RECORD_SHORTCUT;
		this.details = Messages.COMMAND_RECORD_DETAILS;
		this.help = Messages.COMMAND_RECORD_HELP;
	}
	
	public ShowRecordCommand(String[] commandWords) {
		this.name = Messages.COMMAND_RECORD_NAME;
		this.shortcut = Messages.COMMAND_RECORD_SHORTCUT;
		this.details = Messages.COMMAND_RECORD_DETAILS;
		this.help = Messages.COMMAND_RECORD_HELP;
	}

	
	@Override
	public boolean matchCommand(String s) {

		return this.name.equals(s) || this.shortcut.equals(s);
	}

	@Override
	public void execute(GameModel game, GameView view) throws CommandExecuteException {
		try {
			view.showMessage(game.showRecord());
		} catch (RecordException aoe) {
			throw new CommandExecuteException(aoe.getMessage(), aoe);
		}
	}
	
	

}
