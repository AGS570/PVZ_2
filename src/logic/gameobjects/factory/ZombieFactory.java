package logic.gameobjects.factory;

import java.io.InvalidObjectException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import Exceptions.OPException;
import logic.GameWorld;
import logic.Position;
import logic.gameobjects.zombies.BucketHeadZombie;
import logic.gameobjects.zombies.CommonZombie;
import logic.gameobjects.zombies.ExplosiveZombie;
import logic.gameobjects.zombies.SportyZombie;
import logic.gameobjects.zombies.Zombie;
import view.Messages;

public class ZombieFactory {
	private static final List<Zombie> AVAILABLE_ZOMBIES = Arrays.asList(
		      new BucketHeadZombie(),
		      new ExplosiveZombie(),
		      new SportyZombie(),
		      new CommonZombie()
		  );


	public static Zombie spawnZombie(String ZombieName, GameWorld game, Position position)
	        throws InvalidObjectException {

	    if (ZombieName == null || game == null || position == null) {
	        return null;
	    }

	    if (ZombieName.equalsIgnoreCase(Messages.BUCKET_HEAD_ZOMBIE_NAME)
	            || ZombieName.equalsIgnoreCase(Messages.BUCKET_HEAD_ZOMBIE_SYMBOL)) {
	        return new BucketHeadZombie(game, position);
	    }

	    if (ZombieName.equalsIgnoreCase(Messages.SPORTY_ZOMBIE_NAME)
	            || ZombieName.equalsIgnoreCase(Messages.SPORTY_ZOMBIE_SYMBOL)) {
	        return new SportyZombie(game, position);
	    }

	    if (ZombieName.equalsIgnoreCase(Messages.EXPLOSIVE_ZOMBIE_NAME)
	            || ZombieName.equalsIgnoreCase(Messages.EXPLOSIVE_ZOMBIE_SYMBOL)) {
	        return new ExplosiveZombie(game, position);
	    }

	    if (ZombieName.equalsIgnoreCase(Messages.ZOMBIE_NAME)
	            || ZombieName.equalsIgnoreCase(Messages.ZOMBIE_SYMBOL)) {
	        return new CommonZombie(game, position);
	    }

	    throw new InvalidObjectException(Messages.INVALID_GAME_OBJECT);
	}

	public static List<Zombie> getAvailableZombies() {
	    return Collections.unmodifiableList(AVAILABLE_ZOMBIES);
	}
		  // ...

		  
		  
	public Zombie parse(String zombieName,Position pos, GameWorld game) throws OPException{  
			 
		try {		  
				  
			return spawnZombie(zombieName, game,pos);
			  
		}catch(NumberFormatException nfe) {
			throw new OPException(nfe);
			}
		catch(InvalidObjectException ioe) {
			throw new OPException(ioe);
			}
			  
			  
			  //if (!p.inBoard() ) return null;
	      	  //if(!game.isEmpty(p)) return null;
			  
	}

	public String list() {
		// TODO Auto-generated method stub
			  
		StringBuilder result = new StringBuilder();

		for(int i =0;i<AVAILABLE_ZOMBIES.size();i++) {
			Zombie p = AVAILABLE_ZOMBIES.get(i);
			// result.append(p.getNameAndShortcut());
			result.append(p.getDescription());
				   
			result.append(Messages.LINE_SEPARATOR);
			}
			   

		return result.toString();
					   
	}
}
