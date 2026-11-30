package logic.record;

import Exceptions.RecordException;
import control.Level;

public interface RecordsManager {

	void saveRecord(Level level, int score) throws RecordException;
	int getRecord(Level level) throws RecordException;
	String showRecord(Level level) throws RecordException;

}
