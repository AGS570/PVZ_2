package logic.gameobjects.zombies;







import java.util.Random;

import control.Level;
import logic.Game;
import logic.GameModel;
import logic.GameWorld;
import logic.Position;
import logic.gameobjects.GameObject;

/**
 * Manages the full lifecycle of zombies for a game session.
 *
 * <p>Responsibilities: deciding each cycle whether to spawn a new zombie
 * (probabilistically, subject to the remaining quota from {@link Level}),
 * delegating per-cycle updates and dead-removal to the underlying
 * {@link ZombieList}, and answering win/loss queries
 *
 */
public class ZombieManager {

	private GameWorld game;

	private Level level;

	private Random rand;

	private int remainingZombies;
	private int totalZombies;
	private int deadZombies;

	public ZombieManager(GameWorld game, Level level, Random rand) {
		this.game = game;
		this.level = level;
		this.rand = rand;
		this.remainingZombies = level.getNumberOfZombies();
		this.totalZombies = this.remainingZombies;
		this.deadZombies = 0;
	}

	/**
	 * Checks if the game should add (if possible) a zombie to the game.
	 * 
	 * @return <code>true</code> if a zombie should be added to the game.
	 */
	private boolean shouldAddZombie() {
		return rand.nextDouble() < level.getZombieFrequency();
	}
	
	/**
	 * Return a random row within the board limits.
	 * 
	 * @return a random row.
	 */
	private int randomZombieRow() {
		return rand.nextInt(game.NUM_ROWS);
	}
	
	public boolean addZombie() {
	    if (this.remainingZombies > 0) {
	        int row = randomZombieRow();
	        return addZombie(row);
	    }
	    return false;
	}

	public boolean addZombie(int row) {
	    int zombieType = rand.nextInt(4);
	    boolean canAdd = getRemainingZombies() > 0 && shouldAddZombie()
	            && isPositionEmpty(GameWorld.NUM_COLS, row);

	    if (canAdd) {
	        this.remainingZombies--;
	        Position p = new Position(row, GameWorld.NUM_COLS);
	        this.game.addZombie(this.spawnRandomTypeZombie(zombieType, p));
	    }
	    return canAdd;
	}

	private GameObject spawnRandomTypeZombie(int r, Position p) {
	    switch (r) {
	        case 0: return new CommonZombie(this.game, p);
	        case 1: return new BucketHeadZombie(this.game, p);
	        case 2: return new SportyZombie(this.game, p);
	        default: return new ExplosiveZombie(this.game, p);
	    }
	}	

	private boolean isPositionEmpty(int numCols, int row) {

		Position np = new Position(row, numCols);
		return game.isEmpty(np);
	}

	// por hacer------------------------------------
	public int getRemainingZombies() {
		
		return this.remainingZombies;
	}

	
	
	public boolean zombiesRemain() {
		return (this.remainingZombies > 0);
	}



	public void finishGame(boolean b, GameModel game) {
		
		game.finishGame(b);
	}

	public void update() {

		if(this.allZombiesDead())game.pWins();
		this.addZombie();
		
	}
	public void zombieDied() {
	    deadZombies++;
	}
	
	public boolean allZombiesDead() {
	    return deadZombies >= totalZombies;
	}

	public String list() {

		return null;
	}
}