package logic;

import Exceptions.AOException;
import Exceptions.NotCatchablePositionException;
import Exceptions.RecordException;
import logic.gameobjects.zombies.Zombie;


public interface GameModel {
	public void reset();
	public void help();
	public void addPlant(String PlantName, Position Pos) throws AOException;
	public void addZombie(String zombieName, Position Pos)throws AOException;
	public void addPlantCheat(String PlantName, Position Pos)throws AOException;
	public void quit();
	public void finishGame(boolean b);
	public boolean hasGameFinished();
	public boolean playerQuits();
	public boolean playerWins();
	public void update();
	void zombieDied();
	void ZombiesWin();
	public void reset(String level, long seed);
	public String showRecord() throws RecordException;
	public void saveRecord() throws RecordException;
	public void loadRecords() throws RecordException;
	public void catchSun(Position pos) throws NotCatchablePositionException;
	
}
