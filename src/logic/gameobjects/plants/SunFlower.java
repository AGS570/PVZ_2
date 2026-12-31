package logic.gameobjects.plants;

import logic.GameWorld;
import action.GameAction;
import logic.Position;
import utils.Utilidades;
import view.Messages;

public class SunFlower extends Plant{
	
	private static final int SOLES = 20;
	
	private int coolDown;
	
	public SunFlower(GameWorld game, Position p) {
		super(game, p);
		
		this.coolDown = 3;
		this.health = 1;
		this.name = Messages.SUNFLOWER_NAME;
		this.description = Messages.SUNFLOWER_DESCRIPTION;
		this.icon = Messages.SUNFLOWER_ICON;
		this.nameAndShortcut = Messages.SUNFLOWER_NAME_AND_SHORTCUT;
		this.cost = Utilidades.SUNFLOWER_COST;
		this.symbol = Messages.SUNFLOWER_SYMBOL;
	}
	
	public SunFlower() {
		
	    this.coolDown = 3;
	    this.health = 1;
	    this.name = Messages.SUNFLOWER_NAME;
	    this.description = Messages.SUNFLOWER_DESCRIPTION;
	    this.icon = Messages.SUNFLOWER_ICON;
	    this.symbol = Messages.SUNFLOWER_SYMBOL;
	    this.nameAndShortcut = Messages.SUNFLOWER_NAME_AND_SHORTCUT;
	    this.cost = Utilidades.SUNFLOWER_COST;
	}
	

	@Override 
	public void update() {
		this.checkHealth();
		if (this.coolDown <= 0 && this.isAlive) {
			
			this.getSun();
			this.coolDown = 2;
		}else this.coolDown--;
	}

	private void getSun() {
		this.game.pushAction(new GameAction() {
			@Override
			public void execute(GameWorld game) {
				game.addSun();
			}
		});
	}

	@Override
	public void onEnter() {
		
		
	}

	@Override
	public void onExit() {
		
	}
	
	

}
