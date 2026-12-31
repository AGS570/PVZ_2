package logic.gameobjects.zombies;

import logic.GameWorld;
import logic.Position;
import view.Messages;

public class CommonZombie extends Zombie{

	public CommonZombie(GameWorld game, Position p) {
		super(game, p);
	
		
		this.name = Messages.ZOMBIE_NAME;
		this.description = Messages.ZOMBIE_DESCRIPTION;
		this.icon = Messages.ZOMBIE_ICON;
		this.nameAndShortcut = Messages.ZOMBIE_NAME_AND_SHORTCUT;
		this.symbol = Messages.ZOMBIE_SYMBOL;
	}
	
	public CommonZombie() {
	
		this.speed = 2;
		this.damage =1;
		this.health = 5;
		this.cyclesToMove = this.speed - 1;
		this.name = Messages.ZOMBIE_NAME;
		this.description = Messages.ZOMBIE_DESCRIPTION;
		this.icon = Messages.ZOMBIE_ICON;
		this.nameAndShortcut = Messages.ZOMBIE_NAME_AND_SHORTCUT;
		this.symbol = Messages.ZOMBIE_SYMBOL;
	}
}
