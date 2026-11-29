package logic.gameobjects.factory;

import java.io.IOException;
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
import utils.Utilidades;
import view.Messages;

public class PlantFactory {

	  private static final List<Plant> AVAILABLE_PLANTS = Arrays.asList(
	      new SunFlower(),
	      new PeaShooter(),
	      new WallNut(),
	      new CherryBomb()
	  );


	  public static Plant spawnPlant(String plantName, GameWorld game, Position position) throws IOException {
		    if (plantName == null || game == null || position == null) {
		        return null;
		    }

		    switch (plantName.toLowerCase()) {
		        case "sunflower":
		        case "s":
		        	
		        	return new SunFlower(game, position);
		            
		            

		        case "peashooter":
		        case "p":
		        	
		        	return new PeaShooter(game, position);
		            
		        case "wallnut":
		        case "wn":
		        	
		        	return new WallNut(game, position);
		            
		            

		        case "cherrybomb":
		        case "c":
		        	
		        	return new CherryBomb(game, position);
		            
		            
		    }

		    throw new IOException(Messages.INVALID_GAME_OBJECT);
		    //return null;
		}

	  public static List<Plant> getAvailablePlants() {
	    return Collections.unmodifiableList(AVAILABLE_PLANTS);
	  }
	  // ...

	  
	  
	  public Plant parse(String[] commandWords, GameWorld game) throws OPException {
		  if(commandWords == null || commandWords.length != 4) throw new OPException(Messages.COMMAND_PARAMETERS_MISSING);
		  
			 
		  try {
			  
			  int r = Integer.parseInt(commandWords[2]);
			  int c = Integer.parseInt(commandWords[3]);
	
			  Position p = new Position(r,c);
			  
			  return spawnPlant(commandWords[1], game, p);
		  
		  }catch(NumberFormatException nfe) {
			  throw new OPException(nfe);
		  }catch(IOException ioe) {
			  throw new OPException(ioe);
		  }
		  
	  }

	  public String list() {
		// TODO Auto-generated method stub
		  
		   StringBuilder result = new StringBuilder();

		   for(int i =0;i<AVAILABLE_PLANTS.size();i++) {
			   Plant p = AVAILABLE_PLANTS.get(i);
			   
			   result.append(p.getDescription());
			   
			   result.append(Messages.LINE_SEPARATOR);
		   }
		   

		   return result.toString();
				   
	  }
	  
}



