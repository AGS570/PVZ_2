package logic.gameobjects.plants;

import action.ExplosionAction;
import action.GameAction;
import action.PlantExplosionAction;
import logic.GameWorld;
import logic.Position;
import logic.gameobjects.GameItem;
import utils.Utilidades;
import view.Messages;

public class CherryBomb extends Plant{
	private int timer;
	public CherryBomb(GameWorld game, Position p) {
		super(game, p);
		// TODO Auto-generated constructor stub
		this.health = 2;
		this.name = Messages.CHERRY_BOMB_NAME;
		this.description = Messages.CHERRY_BOMB_DESCRIPTION;
		this.icon = Messages.CHERRY_BOMB_ICON;
		this.nameAndShortcut = Messages.CHERRY_BOMB_NAME_SHORTCUT;
		this.cost = Utilidades.CHERRY_BOMB_COST;
		this.symbol = Messages.CHERRY_BOMB_SYMBOL;
		this.timer = 2;
		this.damage =10;
	}

	 public CherryBomb() {
	        super();
	        this.health = 2	;
	        this.name = Messages.CHERRY_BOMB_NAME;
	        this.description = Messages.CHERRY_BOMB_DESCRIPTION;
	        this.icon = Messages.CHERRY_BOMB_ICON;
	        this.nameAndShortcut = Messages.CHERRY_BOMB_NAME_SHORTCUT;
	        this.cost = Utilidades.CHERRY_BOMB_COST;
	        this.symbol = Messages.CHERRY_BOMB_SYMBOL;
	        
	        this.damage = 10;
	    }

	    @Override
	    public void update() {
	        this.checkHealth();

	        if (this.isAlive) {
	        	if (timer == 1) this.icon = " C[%02d]";
	        	else if(this.timer == 0){
	        		
	        		this.explode();
	        	}
	        	this.timer -- ;
	        		
	        }

	    }

	    private void explode() {
			
	    	this.isAlive = false;
	    	this.health = 0;
	    	this.game.pushAction(new PlantExplosionAction(this.position,this.damage)); 
	    	this.death();
			
		}

		@Override
	    public boolean attack(GameItem other) {
	        if (other == null) {
	            return false;
	        }

	        if (other.isInRow(this.position)) {
	            return other.receiveAttack(this,this.damage);
	        }

	        return false;
	    }

		@Override
		public void onEnter() {
			
			
		}

		@Override
		public void onExit() {
			
			
		}

}
