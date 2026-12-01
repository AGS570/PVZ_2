package logic.gameobjects.factory;


import java.io.InvalidObjectException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import Exceptions.OPException;
import logic.GameWorld;
import logic.Position;
import logic.gameobjects.plants.CherryBomb;
import logic.gameobjects.plants.PeaShooter;
import logic.gameobjects.plants.Plant;
import logic.gameobjects.plants.SunFlower;
import logic.gameobjects.plants.WallNut;
import view.Messages;

public class PlantFactory {

	  private static final List<Plant> AVAILABLE_PLANTS = Arrays.asList(
	      new SunFlower(),
	      new PeaShooter(),
	      new WallNut(),
	      new CherryBomb()
	  );

/*
	  public static Plant spawnPlant(String plantName, GameWorld game, Position position) throws InvalidObjectException {
		  if (plantName == null || game == null || position == null) {
		        return null;
		    }
		  
		  
		  for(Plant o: AVAILABLE_PLANTS) {
			  if(o.matchName(plantName)||o.matchSymbol(plantName)) {
				  return new o.create(game,position);
			  }
		  }
	  }
*/	  
	  public static Plant spawnPlant(String plantName, GameWorld game, Position position)
		        throws InvalidObjectException {

		    if (plantName == null || game == null || position == null) {
		        return null;
		    }

		    if (plantName.equalsIgnoreCase(Messages.SUNFLOWER_NAME)
		            || plantName.equalsIgnoreCase(Messages.SUNFLOWER_SYMBOL)) {
		        return new SunFlower(game, position);
		    }

		    if (plantName.equalsIgnoreCase(Messages.PEASHOOTER_NAME)
		            || plantName.equalsIgnoreCase(Messages.PEASHOOTER_SYMBOL)) {
		        return new PeaShooter(game, position);
		    }

		    if (plantName.equalsIgnoreCase(Messages.WALL_NUT_NAME)
		            || plantName.equalsIgnoreCase(Messages.WALL_NUT_SYMBOL)) {
		        return new WallNut(game, position);
		    }

		    if (plantName.equalsIgnoreCase(Messages.CHERRY_BOMB_NAME)
		            || plantName.equalsIgnoreCase(Messages.CHERRY_BOMB_SYMBOL)) {
		        return new CherryBomb(game, position);
		    }

		    throw new InvalidObjectException(Messages.INVALID_GAME_OBJECT);
		}

	  public static List<Plant> getAvailablePlants() {
	    return Collections.unmodifiableList(AVAILABLE_PLANTS);
	  }
	  // ...

	  
	  
	  public Plant parse(String plantName, Position pos,GameWorld game) throws OPException {
		  	  try {
			  
			  return spawnPlant(plantName, game, pos);
		  
		  }catch(NumberFormatException|InvalidObjectException ex) {
			  throw new OPException(ex);
		  }
		  
	  }

	  public String list() {
		  
		   StringBuilder result = new StringBuilder();

		   for(int i =0;i<AVAILABLE_PLANTS.size();i++) {
			   Plant p = AVAILABLE_PLANTS.get(i);
			   
			   result.append(p.getDescription());
			   
			   result.append(Messages.LINE_SEPARATOR);
		   }
		   return result.toString();				   
	  }
	  
}



