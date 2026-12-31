package logic.gameobjects.zombies;

import action.ExplosionAction;
import action.ZombieExplosionAction;
import logic.GameWorld;
import logic.Position;
import view.Messages;

public class ExplosiveZombie extends Zombie{
	private int exDamage;
	public ExplosiveZombie(GameWorld game, Position p) {
		super(game, p);

		this.name = Messages.EXPLOSIVE_ZOMBIE_NAME;
		this.description = Messages.ZOMBIE_DESCRIPTION;
		this.icon = Messages.EXPLOSIVE_ZOMBIE_ICON;
		this.nameAndShortcut = Messages.ZOMBIE_NAME_AND_SHORTCUT;
		this.symbol = Messages.EXPLOSIVE_ZOMBIE_SYMBOL;
		this.exDamage = 3;
	}

	public ExplosiveZombie() {

		super();
		this.name = Messages.EXPLOSIVE_ZOMBIE_NAME;
		this.description = Messages.ZOMBIE_DESCRIPTION;
		this.icon = Messages.EXPLOSIVE_ZOMBIE_ICON;
		this.nameAndShortcut = Messages.ZOMBIE_NAME_AND_SHORTCUT;
		this.symbol = Messages.EXPLOSIVE_ZOMBIE_SYMBOL;
	}
	/*
	@Override
	 public void checkHealth() {
        if (this.health <= 0 && this.isAlive) {
        	this.health=0;
            this.death();
            this.onExit();
        }
    }
	*/
	@Override
	public void onExit() {
		
		this.game.pushAction(new ZombieExplosionAction(this.position,this.exDamage)); 
		//suamr puntage
		//restatr 1 a zombiesRemaining
	}
}
