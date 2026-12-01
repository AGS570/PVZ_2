package command;

import Exceptions.AOException;
import Exceptions.CommandExecuteException;
import Exceptions.CommandParseException;
import Exceptions.InvalidPositionException;
import logic.GameModel;
import logic.Position;
import view.GameView;
import view.Messages;

public class AddZombieCommand extends Command{

	private String zombieName;
	private Position pos;
	public AddZombieCommand() {
		this.name = Messages.COMMAND_ADD_ZOMBIE_NAME;
		this.shortcut = Messages.COMMAND_ADD_ZOMBIE_SHORTCUT;
		this.details = Messages.COMMAND_ADD_ZOMBIE_DETAILS;
		this.help = Messages.COMMAND_ADD_ZOMBIE_HELP;
	}
	
	public AddZombieCommand(String zombieName, Position Pos) {
		// TODO Auto-generated constructor stub
		this.name = Messages.COMMAND_ADD_ZOMBIE_NAME;
		this.shortcut = Messages.COMMAND_ADD_ZOMBIE_SHORTCUT;
		this.details = Messages.COMMAND_ADD_ZOMBIE_DETAILS;
		this.help = Messages.COMMAND_ADD_ZOMBIE_HELP;
		
		this.zombieName = zombieName;
		this.pos = Pos;
	}

	@Override
	public boolean matchCommand(String s) {
		// TODO Auto-generated method stub
		return this.name.equals(s) || this.shortcut.equals(s);
	}

	@Override
	public Command create(String[] commandWords) throws CommandParseException{
		if(commandWords.length == 0 || commandWords == null)throw new CommandParseException(Messages.COMMAND_PARAMETERS_MISSING);
		if (commandWords.length != 4) {
		    throw new CommandParseException(Messages.COMMAND_INCORRECT_PARAMETER_NUMBER);
		  }
		
		try {
			  
			  int r = Integer.parseInt(commandWords[2]);
			  int c = Integer.parseInt(commandWords[3]);
	
			  Position p = new Position(r,c);
			  p.validate();
			  
			  return new AddZombieCommand(commandWords[1],pos);	
		  }catch(NumberFormatException|InvalidPositionException nfe) {
			  throw new CommandParseException(nfe);
		  }
		
	}

	@Override
	public void execute(GameModel game, GameView view) throws CommandExecuteException{
		// TODO Auto-generated method stub
		try {
			
			String r = game.addZombie(zombieName,pos);
			if(!r.equalsIgnoreCase("ok"))view.showError(r);
		}catch(AOException aoe) {
			throw new CommandExecuteException(aoe);
		}
	}
}
