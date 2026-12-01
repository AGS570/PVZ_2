package logic.gameobjects.zombies;

import logic.GameWorld;
import logic.Position;
import view.Messages;

public class SportyZombie extends Zombie{

	public SportyZombie(GameWorld game, Position p) {
		super(game, p);

		this.health = 2;
		this.fr = 1;
		this.name = Messages.SPORTY_ZOMBIE_NAME;
		this.description = Messages.ZOMBIE_DESCRIPTION;
		this.icon = Messages.SPORTY_ZOMBIE_ICON;
		this.nameAndShortcut = Messages.ZOMBIE_NAME_AND_SHORTCUT;
		this.symbol = Messages.SPORTY_ZOMBIE_SYMBOL;
	}
	
	public SportyZombie() {

		super();
		this.health = 2;
		this.fr = 1;
		this.name = Messages.SPORTY_ZOMBIE_NAME;
		this.description = Messages.ZOMBIE_DESCRIPTION;
		this.icon = Messages.SPORTY_ZOMBIE_ICON;
		this.nameAndShortcut = Messages.ZOMBIE_NAME_AND_SHORTCUT;
		this.symbol = Messages.SPORTY_ZOMBIE_SYMBOL;
	}

	@Override
	public void update() {

		this.checkHealth();
		this.win();
		if(this.isAlive ) {
			Position np = this.position.newPosition();
			if(!move(np)) {
				this.game.doAttack(this);
			}
			
		}
	}
	
}
