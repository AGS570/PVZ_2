package logic.record;

import Exceptions.RecordException;
import control.Level;

public interface RecordsManager {


	String showRecord(Level level) throws RecordException;

}
