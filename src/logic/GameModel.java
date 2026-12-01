package logic;

import Exceptions.AOException;
import Exceptions.NotCatchablePositionException;
import Exceptions.RecordException;
import logic.gameobjects.zombies.Zombie;


public interface GameModel {
	public void reset();
	public void help();
	public String addPlant(String PlantName, Position Pos) throws AOException;
	public String addZombie(String zombieName, Position Pos)throws AOException;
	public String addPlantCheat(String PlantName, Position Pos)throws AOException;
	public void quit();
	public void finishGame(boolean b);
	public boolean hasGameFinished();
	public boolean playerQuits();
	public String listPlants();
	public boolean playerWins();
	public void update();
	void zombieDied();
	void ZombiesWin();
	public String listZombies();
	public void reset(String level, long seed);
	public String catchSun(int r, int c) throws NotCatchablePositionException;
	public String showRecord() throws RecordException;
	public void saveRecord() throws RecordException;
	public void loadRecords() throws RecordException;
	
}
