package logic.gameobjects.zombies;

import logic.GameWorld;
import logic.Position;
import view.Messages;

public class BucketHeadZombie extends Zombie{

	public BucketHeadZombie(GameWorld game, Position p) {
		super(game, p);
		// TODO Auto-generated constructor stub
		this.health =8;
		this.speed = 4;
		this.cyclesToMove = this.speed - 1;
		this.name = Messages.BUCKET_HEAD_ZOMBIE_NAME;
		this.description = Messages.ZOMBIE_DESCRIPTION;
		this.icon = Messages.BUCKET_HEAD_ZOMBIE_ICON;
		this.nameAndShortcut = Messages.ZOMBIE_NAME_AND_SHORTCUT;
		this.symbol = Messages.BUCKET_HEAD_ZOMBIE_SYMBOL;
	}

	public BucketHeadZombie() {
		// TODO Auto-generated constructor stub
		super();
		this.health =8;
		this.speed = 4;
		this.cyclesToMove = this.speed - 1;
		this.name = Messages.BUCKET_HEAD_ZOMBIE_NAME;
		this.description = Messages.ZOMBIE_DESCRIPTION;
		this.icon = Messages.BUCKET_HEAD_ZOMBIE_ICON;
		this.nameAndShortcut = Messages.ZOMBIE_NAME_AND_SHORTCUT;
		this.symbol = Messages.BUCKET_HEAD_ZOMBIE_SYMBOL;
	}

}
