	package command;

import java.io.InvalidObjectException;

import Exceptions.AOException;
import Exceptions.CommandExecuteException;
import Exceptions.CommandParseException;
import Exceptions.InvalidPositionException;
import Exceptions.OPException;
import logic.GameModel;
import logic.Position;
import view.GameView;
import view.Messages;

public class AddPlantCheatCommand extends Command{
	private String plantName;
	private Position pos;
	public AddPlantCheatCommand() {
		this.name = Messages.COMMAND_CHEAT_PLANT_NAME;
		this.shortcut = Messages.COMMAND_ADD_PLANT_CHEAT_SHORTCUT;
		this.details = Messages.COMMAND_ADD_PLANT_CHEAT_DETAILS;
		this.help = Messages.COMMAND_CHEAT_PLANT_HELP;
	}
	
	public AddPlantCheatCommand(String PlantName, Position Pos) {
		this.name = Messages.COMMAND_ADD_PLANT_CHEAT_NAME;
		this.shortcut = Messages.COMMAND_ADD_PLANT_CHEAT_SHORTCUT;
		this.details = Messages.COMMAND_ADD_PLANT_CHEAT_DETAILS;
		this.help = Messages.COMMAND_ADD_PLANT_CHEAT_HELP;
		this.plantName = PlantName;
		this.pos = Pos;
	}

	@Override
	public boolean matchCommand(String s) {
		// TODO Auto-generated method stub
		return this.name.equals(s) || this.shortcut.equals(s);
	}

	@Override
	public Command create(String[] commandWords) throws CommandParseException {
		if (commandWords == null || commandWords.length == 0) {
			throw new CommandParseException(Messages.COMMAND_PARAMETERS_MISSING);
		}
		if (commandWords.length != 4) {
		    throw new CommandParseException(Messages.COMMAND_PARAMETERS_MISSING);
		}

		try {
			Position p = Position.create(commandWords[3], commandWords[2]);
			return new AddPlantCheatCommand(commandWords[1], p);
		} catch (NumberFormatException | InvalidPositionException nfe) {
			throw new CommandParseException(nfe.getMessage(), nfe);
		}
	}

	@Override
	public void execute(GameModel game, GameView view) throws CommandExecuteException {
	    try {
	    	game.addPlantCheat(plantName, pos);
	    	game.update();
	        view.showGame();
	    } catch (AOException aoe) {
	        throw new CommandExecuteException(aoe.getMessage(), aoe);
	    }
	}
}
