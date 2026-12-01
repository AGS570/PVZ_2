package command;

import java.util.Arrays;
import java.util.List;

import Exceptions.CommandParseException;
import view.Messages;

public class CommandFactory {
	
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



}
