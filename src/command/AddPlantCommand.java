package command;

import Exceptions.AOException;
import Exceptions.CommandExecuteException;
import Exceptions.CommandParseException;
import logic.GameModel;
import view.GameView;
import view.Messages;

public class AddPlantCommand extends Command{

	String[] plantWords;
	public AddPlantCommand() {
		this.name = Messages.COMMAND_ADD_PLANT_NAME;
		this.shortcut = Messages.COMMAND_ADD_PLANT_SHORTCUT;
		this.details = Messages.COMMAND_ADD_PLANT_DETAILS;
		this.help = Messages.COMMAND_ADD_PLANT_HELP;
	}
	
	public AddPlantCommand(String[] commandWords) {
		this.name = Messages.COMMAND_ADD_PLANT_NAME;
		this.shortcut = Messages.COMMAND_ADD_PLANT_SHORTCUT;
		this.details = Messages.COMMAND_ADD_PLANT_DETAILS;
		this.help = Messages.COMMAND_ADD_PLANT_HELP;
		this.plantWords = commandWords;
	}

	@Override
	public boolean matchCommand(String s) {
		// TODO Auto-generated method stub
		return this.name.equals(s) || this.shortcut.equals(s);
	}

	@Override
	public Command create(String[] commandWords) throws CommandParseException{
		// TODO Auto-generated method stub
		if (commandWords.length == 0 || commandWords.length < 4) {
		    throw new CommandParseException(Messages.COMMAND_INCORRECT_PARAMETER_NUMBER);
		  }
		return new AddPlantCommand(commandWords);
	}

	@Override
	public void execute(GameModel game, GameView view) throws CommandExecuteException{
		// TODO Auto-generated method stub
		try {	
			String r = game.addPlant(this.plantWords);
			if(!r.equalsIgnoreCase("ok"))view.showError(r);
		}catch(AOException aoe) {
			throw new CommandExecuteException(aoe);
		}
	}
}
