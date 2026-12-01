package logic.gameobjects.plants;

import logic.DeathCause;
import logic.GameWorld;
import logic.Position;
import logic.gameobjects.GameItem;
import logic.gameobjects.GameObject;
import logic.gameobjects.zombies.Zombie;
import view.Messages;

public abstract class Plant extends GameObject{
	
	protected int cost;
	private int coolDown = 3;
	public Plant(GameWorld game, Position p) {
		super(game, p);
		
		cost =0;
		this.damage =0;
	}

	
	public Plant() {
		super();
		
	}
	

	
	


///--------------------------------------------
/// 
/// REVISAR
/// 
/// --------------------------------------------

	public int getCost() {
		return cost;
	}


public boolean isInValidPosition() {
	// TODO Auto-generated method stub
	return this.position.inBoard();
}


public boolean isInPosition(GameObject go) {
	
	return go.isInPosition(position);
}

@Override
public String getDescription() {
    return this.description.formatted(this.cost,this.damage,this.health);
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
public boolean receiveAttack(Zombie obj, int damage) {
	 if (!this.isAlive || damage <= 0) {
         return false;
     }

     this.health -= damage;
     this.checkHealth();
     return true;
}


@Override
public boolean receiveAttack(PeaShooter obj, int damage) {
	
	return false;
}

@Override
public boolean receiveZombieDamage(int damage,DeathCause dc) {
	this.health -= damage;
	this.checkHealth();
	return true;
}


public String getName() {
	// TODO Auto-generated method stub
	return this.name;
}
}
