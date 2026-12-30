package logic.gameobjects.zombies;

import logic.DeathCause;
import logic.GameWorld;
import logic.Position;
import logic.gameobjects.GameItem;
import logic.gameobjects.GameObject;
import logic.gameobjects.plants.PeaShooter;
import view.Messages;

public abstract class Zombie extends GameObject{

	protected int fr;
	
	
	public Zombie(GameWorld game, Position p) {
		super(game, p);
		
		this.fr = 2;
		this.damage =1;
		this.health = 5;
		
		this.name = Messages.ZOMBIE_NAME;
		this.description = Messages.ZOMBIE_DESCRIPTION;
		this.icon = Messages.ZOMBIE_ICON;
		this.nameAndShortcut = Messages.ZOMBIE_NAME_AND_SHORTCUT;
	}
	
	
	public Zombie() {
		
		this.fr = 2;
		this.damage =1;
		this.health = 5;
		this.name = Messages.ZOMBIE_NAME;
		this.description = Messages.ZOMBIE_DESCRIPTION;
		this.icon = Messages.ZOMBIE_ICON;
		this.nameAndShortcut = Messages.ZOMBIE_NAME_AND_SHORTCUT;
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
	
	
	@Override
    public boolean attack(GameItem other) {
        if (other == null) {
            return false;
        }

        Position nextPosition = this.position.newPosition();

        if (other.isInPosition(nextPosition)) {
            return other.receiveAttack(this,this.damage);
        }

        return false;
    }
	
	@Override
	public void onEnter() {
		//Restar 1 a zombiesRemaining
	}
	
	@Override
	public void onExit() {
		/*
		- sumar la puntuacion
		*/
				
	}
	
	protected boolean move(Position np) {
		if(game.isInsideBoard(np) && game.isEmpty(np)) {
			if(this.fr == 0) {
				this.position = np;
				this.fr = 2;
				return true;				
			}else {
				fr--;		
			}
			return false;
		}else return false;
	}


	
	@Override
	protected void death() {
	    super.death();
	    game.zombieDied();
	}	
	
	protected void win() {
		if(this.position.ReachedHome())this.game.ZombiesWin();
	}


	@Override
	public boolean isInExplosionRange(GameItem other) {
		
		return false;
	}


	@Override
	public boolean receiveAttack(GameObject obj, int damage) {
		
		return false;
	}


	@Override
	public boolean receiveAttack(Zombie obj, int dmg) {
		
		return false;
	}

	@Override
	public String getDescription() {
		return this.description.formatted(this.name,this.fr,damage,health);
	}

	@Override
	public boolean receiveAttack(PeaShooter obj, int damage) {
		 if (!this.isAlive || damage <= 0) {
	            return false;
	        }

	        this.health -= damage;
	        this.checkHealth();
	        if(!this.isAlive)this.game.AddPoints(DeathCause.NORMAL);
	        return true;
	}

	@Override
	public boolean receivePlantExplosionDamage(int damage) {
		if (!this.isAlive || damage <= 0) {
            return false;
        }
		this.health -= damage;
    	this.checkHealth();
    	if(!this.isAlive)this.game.AddPoints(DeathCause.EXPLOSION);
    	return true;
    }
	

}
