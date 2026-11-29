package logic;

import java.util.ArrayList;
import java.util.List;

import logic.gameobjects.GameItem;
import logic.gameobjects.GameObject;
import view.Messages;



public class GameObjectContainer {

	  private final List<GameObject> gameObjects;	
	  public GameObjectContainer() {
	    gameObjects = new ArrayList<>();
	  }
	  /*
	  public void update() {
		// TODO Auto-generated method stub
		for(GameObject go: gameObjects) {
			go.update();
		}
	  }
	  */
	  public void update() {
		    for (GameObject go : new ArrayList<>(gameObjects)) {
		        go.update();
		    }
		}
	  /*private void clean() {
		// TODO Auto-generated method stub
		  for(GameObject go: gameObjects) {
			  
				if(!go.isAlive()) {
					this.gameObjects.remove(go);
				}
			}
	  }*/
	  
	  
	 public boolean clean() {
		  boolean res = false;
		    for (int i = 0; i < gameObjects.size(); i++) {
		    	GameObject object = gameObjects.get(i);
		        if (!gameObjects.get(i).isAlive()) {
		        	object.onExit();
		            gameObjects.remove(i);
		            i--;
		            res = true;
		        }
		    }
		    return res;
		}
	  
	  public void addObject(GameObject obj) {
		  this.gameObjects.add(obj);
		  obj.onEnter();
	  }
	  public boolean doAttack(GameItem obj) {
		// TODO Auto-generated method stub
		for(GameObject o: this.gameObjects) {
			if(obj.attack(o))return true;
		}
		return false;
	  }
	  public boolean isPositionEmpty(Position position) {
		// TODO Auto-generated method stub
		for(GameObject go : gameObjects) {
			if(go.isInPosition(position)&& go.blocksMovement())return false;
		}
		return true;
	  }
	  
	  public String positionToString(Position position) {
		    StringBuilder result = new StringBuilder();

		    for (GameObject o : this.gameObjects) {
		        if (o.isInPosition(position)&& result.indexOf(String.valueOf( o.getIcon().charAt(0)))==-1) {
		            if (result.length() > 0) {
		                result.append(" ");
		            }
		            result.append(o.getIcon());
		        }
		    }

		    return result.length() > 0 ? result.toString() : " ";
		}
	
	  public void receiveDamage(Position nPos, int damage, DeathCause dc) {
		// TODO Auto-generated method stub
		for(GameObject o: this.gameObjects) {
			if(o.isInPosition(nPos))o.receiveDamage(damage,dc);
		}
	}
	  
	  public void receivePlantDamage(Position nPos, int damage, DeathCause dc) {
			// TODO Auto-generated method stub
			for(GameObject o: this.gameObjects) {
				if(o.isInPosition(nPos))o.receivePlantDamage(damage, dc);
			}
		}
	  
	  public void receiveZombieDamage(Position nPos, int damage, DeathCause dc) {
			// TODO Auto-generated method stub
			for(GameObject o: this.gameObjects) {
				if(o.isInPosition(nPos))o.receiveZombieDamage(damage, dc);
			}
		}
	  public boolean catchSuns(Position nPos) {
		    boolean caught = false;
		    for (GameObject o : this.gameObjects) {
		        if (o.isInPosition(nPos)) {
		            if (o.getSuns()) {
		                caught = true;
		            }
		        }
		    }
		    return caught;
		}
	  
	  
	//...
	  
}
