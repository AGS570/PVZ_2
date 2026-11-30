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


		  public static Zombie spawnZombie(String ZombieName, GameWorld game, Position position) throws InvalidObjectException{
			    if (ZombieName == null || game == null || position == null) {
			        return null;
			    }

			    switch (ZombieName.toLowerCase()) {
			        case "BucketHead":
			        case "bz":
			        	
			        	return new BucketHeadZombie(game, position);

			        case "sporty":
			        case "sz":
			        	
			        	return new SportyZombie(game, position);
			        
			        case "explosive":
			        case "ez":
			        	
			        	return new ExplosiveZombie(game, position);
			        	
			        case "zombie":
			        case "z":
			        	return new CommonZombie(game, position);
			    }

			    throw new InvalidObjectException(Messages.INVALID_GAME_OBJECT);
			}

		  public static List<Zombie> getAvailableZombies() {
		    return Collections.unmodifiableList(AVAILABLE_ZOMBIES);
		  }
		  // ...

		  
		  
		  public Zombie parse(String[] commandWords, GameWorld game) throws OPException{
			  if(commandWords == null || commandWords.length <= 4) throw new OPException(Messages.COMMAND_PARAMETERS_MISSING);
			  
			 
			  try {
				  
				  int r = Integer.parseInt(commandWords[2]);
				  int c = Integer.parseInt(commandWords[3]);
		
				  Position p = new Position(r,c);
				  
				  return spawnZombie(commandWords[1], game, p);
			  
			  }catch(NumberFormatException nfe) {
				  throw new OPException(nfe);
			  }catch(InvalidObjectException ioe) {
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
