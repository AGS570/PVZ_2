
package logic.gameobjects;

import logic.DeathCause;
import logic.GameWorld;
import logic.Position;

public abstract class GameObject implements GameItem {

    protected GameWorld game;
    protected Position position;
    protected int health;
    protected int damage;
    protected boolean isAlive;

    protected String name = "";
    protected String nameAndShortcut = "";
    protected String description = "";
    protected String icon = "";
    protected String symbol = "";
 

    protected GameObject(GameWorld game, Position position) {
        this.game = game;
        this.position = position;
        this.isAlive = true;
    }

    protected GameObject() {
        this.isAlive = true;
    }

    /*
    public static GameObject create(GameWorld game, Position position) {
    	return new GameObject(game,position);
    }
    */
    @Override
    public boolean isInPosition(Position other) {
        return this.position != null
                && this.position.isEqual(other);
    }

    @Override
    public boolean isInRow(Position other) {
        return this.position != null
                && this.position.isInRow(other);
    }

    public Position getPosition() {
        return this.position;
    }

    public String getIcon() {
        return this.icon.formatted(this.health);
    }

    public String getDescription() {
        return this.description;
    }
    
    public String getSymbol() {
    	return this.symbol;
    }

    public String getNameAndShortcut() {
        return this.nameAndShortcut;
    }

    public boolean isAlive() {
        return this.isAlive;
    }

    public abstract void update();

    public abstract void onEnter();

    public abstract void onExit();

    public void checkHealth() {
        if (this.health <= 0 && this.isAlive) {
        	this.health=0;
            this.death();
        }
    }

    protected void death() {
        this.isAlive = false;
    }


    @Override
    public boolean attack(GameItem other) {
		// TODO Auto-generated method stub
		return false;
	}
    
    public boolean receiveDamage(int damage, DeathCause dc) {
    	this.health -= damage;
    	this.checkHealth();
    	return true;
    }
    
    public boolean receiveZombieDamage(int damage, DeathCause dc) {
    	return false;
    }
    
    public boolean receivePlantDamage(int damage, DeathCause dc) {
    	return false;
    }
    
    public boolean getSuns() {
    	return false;
    }
    
    public boolean blocksMovement() {
        return true;
    }
    
    public boolean matchName(String st) {
    	return this.name.equals(st);
    }
    
    public boolean matchSymbol(String st) {
    	return this.symbol.equals(st);
    }

}
