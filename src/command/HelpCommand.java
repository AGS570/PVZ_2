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
	  
	  protected static final List<Command> AVAILABLE_COMMANDS = Arrays.asList(
		      new AddPlantCommand(),
		      new AddZombieCommand(),
		      new AddPlantCheatCommand(),
		      new ListPlantsCommand(),
		      new ListZombiesCommand(),
		      new ResetCommand(),
		      new HelpCommand(),
		      new ExitCommand(),
		      new UpdateCommand(),
		      new CatchCommand(),
		      new ShowRecordCommand()
		 );

	@Override
	public boolean matchCommand(String s) {
		// TODO Auto-generated method stub
		return this.name.equals(s) || this.shortcut.equals(s);
	}


	
	
	
	@Override
	public void execute(GameModel game, GameView view) throws CommandExecuteException{

	    StringBuilder result = new StringBuilder();

	    for (Command command : AVAILABLE_COMMANDS) {
	        result.append(command.getDetails())
	              .append(": ")
	              .append(command.getHelp())
	              .append(Messages.LINE_SEPARATOR);
	    }

	    view.showMessage(result.toString());
	}
	@Override
	public boolean isCycleCommand() {
	    return false;
	}

	
	
	}
