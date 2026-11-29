package command;

import java.util.Arrays;
import java.util.List;

import Exceptions.CommandExecuteException;
import Exceptions.CommandParseException;
import logic.GameModel;
import view.GameView;
import view.Messages;

public abstract class Command {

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
	  
	  //...
	protected String name = "";
	protected String shortcut = "";
	protected String details = "";
	protected String help = "";
	  //...

	
	public static Command parse(String[] commandWords) throws CommandParseException {
			
		if (commandWords.length == 0) throw new CommandParseException(Messages.COMMAND_PARAMETERS_MISSING);
		  for( Command command : AVAILABLE_COMMANDS)
			  if (command.matchCommand(commandWords[0])) {
				  try {
					  return command.create(commandWords);
				  }catch(CommandParseException cpe) {
					  throw new CommandParseException("PARSE ERROR: "+ cpe.getMessage(),cpe);
				  }
			  }
		throw new CommandParseException(Messages.UNKNOWN_COMMAND);
	  }

	  public abstract boolean matchCommand(String s);

	  public Command create(String[] commandWords) throws CommandParseException{
			// TODO Auto-generated method stubwww
			if (commandWords.length != 1) {
			    throw new CommandParseException(Messages.COMMAND_INCORRECT_PARAMETER_NUMBER);
			  }
			return this;
			
		}

	  public abstract void execute(GameModel game, GameView view) throws CommandExecuteException;

	  public Object getDetails() {
		// TODO Auto-generated method stub
		return details;
	  }

	  public Object getHelp() {
		// TODO Auto-generated method stub
		return help;
	  }
	  public boolean isCycleCommand() {
		    return true;
		}

	  
	  
}


