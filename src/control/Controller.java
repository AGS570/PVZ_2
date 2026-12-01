package control;



import Exceptions.GameException;
import Exceptions.RecordException;
import command.Command;
import command.CommandFactory;
import logic.GameModel;
import logic.GameStatus;
import logic.GameWorld;
import logic.Game;
import view.GamePrinter;
import view.GameView;
import view.Messages;

/**
 * Input/output coordinator of the game (the C in MVC).
 *
 * <p>Owns the game loop: reads a line from stdin, parses it into a
 * command, validates parameters (plant type, position), delegates
 * state changes to {@link Game}, and triggers a board reprint via
 * {@link tp1.pvz.view.GameView>} when the cycle advances. It holds no game
 * state of its own; the source of truth is always {@link Game}.
 */
public class Controller {

	private final GameModel game;
	private final GameStatus gs;
	private final GameView view;

	public Controller(GameModel game, GameStatus gs) {
		this.gs = gs;
		this.game = game;
		this.view = new GamePrinter(gs);
	}

	/**
	 * Runs the game logic.
	 */
	public void run() {
		try {
			game.loadRecords();
			
		
		view.showGame();
		while (!game.hasGameFinished() && !game.playerQuits()) {
			   // 2. Ask for user action
			try {
				
			    String[] words = view.getPrompt();
			    Command command = CommandFactory.parse(words);
			    if (command != null) {
			        // 3-4. Game Action & Update. Draw if required
			        command.execute(game, view);
			        if(command.isCycleCommand()) {
			        	this.game.update();
			        }
			    } else {
			        view.showError(Messages.UNKNOWN_COMMAND);
			    }
			    if(!game.playerQuits()) {
			    	//this.game.update();
				    this.view.showGame();
			    }
			}catch(GameException ge) {
				view.showError(ge.getMessage());
			}
		}
		if (!game.hasGameFinished()) {
		    view.showMessage(Messages.PLAYER_QUITS);
		} else if (game.playerWins()) {
		    view.showMessage(Messages.PLAYER_WINS);
		} else {
		    view.showMessage(Messages.ZOMBIES_WIN);
		}
		
		try {
		    game.saveRecord();
		} catch (GameException ge) {
		    view.showError(ge.getMessage());
		}
		}catch(RecordException re) {
			view.showError(re.getMessage());
		}
	}

}
