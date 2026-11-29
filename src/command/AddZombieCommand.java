package command;

import Exceptions.AOException;
import Exceptions.CommandExecuteException;
import Exceptions.CommandParseException;
import logic.GameModel;
import view.GameView;
import view.Messages;

public class AddZombieCommand extends Command{

	String[] ZombieWords;
	public AddZombieCommand() {
		this.name = Messages.COMMAND_ADD_ZOMBIE_NAME;
		this.shortcut = Messages.COMMAND_ADD_ZOMBIE_SHORTCUT;
		this.details = Messages.COMMAND_ADD_ZOMBIE_DETAILS;
		this.help = Messages.COMMAND_ADD_ZOMBIE_HELP;
	}
	
	public AddZombieCommand(String[] commandWords) {
		// TODO Auto-generated constructor stub
		this.name = Messages.COMMAND_ADD_ZOMBIE_NAME;
		this.shortcut = Messages.COMMAND_ADD_ZOMBIE_SHORTCUT;
		this.details = Messages.COMMAND_ADD_ZOMBIE_DETAILS;
		this.help = Messages.COMMAND_ADD_ZOMBIE_HELP;
		
		this.ZombieWords = commandWords;
	}

	@Override
	public boolean matchCommand(String s) {
		// TODO Auto-generated method stub
		return this.name.equals(s) || this.shortcut.equals(s);
	}

	@Override
	public Command create(String[] commandWords) throws CommandParseException{
		if (commandWords.length == 0 && commandWords.length < 4) {
		    throw new CommandParseException(Messages.COMMAND_INCORRECT_PARAMETER_NUMBER);
		  }
		return new AddZombieCommand(commandWords);	
	}

	@Override
	public void execute(GameModel game, GameView view) throws CommandExecuteException{
		// TODO Auto-generated method stub
		try {
			
			String r = game.addZombie(this.ZombieWords);
			if(!r.equalsIgnoreCase("ok"))view.showError(r);
		}catch(AOException aoe) {
			throw new CommandExecuteException(aoe);
		}
	}
}
