package logic.record;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Scanner;

import Exceptions.RecordException;
import control.Level;
import view.Messages;

public class FileRecordsManager implements RecordsManager  {

	private String file ;
	
	public FileRecordsManager(String file) {
		this.file = file;
	}
	
	public FileRecordsManager() {
		this.file = "PVZ_2/src/record.txt"; //Provisional, luego cambiar la ruta a record.txt y crear el archivo pinchando desde el proyecto
	}
	
	@Override
	public void saveRecord(Level level, int score) throws RecordException{
		ArrayList<String> list = new ArrayList<String>();
		try (Scanner s = new Scanner(new BufferedReader(new FileReader(file)))){	
			boolean found = false;
			int lineNum =0;;
			while (s.hasNextLine()) {
				 String line = s.nextLine();
				 int index = line.indexOf(":");
				 
				 if (index == -1  ||index != line.lastIndexOf(":")) {
	                    throw new RecordException(Messages.RECORD_FILE_CORRUPTED .formatted(file,lineNum));
	             }
				 
				 String difficulty = line.substring(0, index);
				 int record = Integer.parseInt(line.substring(index+1));
				 if(record < 0) {
					 throw new RecordException(Messages.RECORD_FILE_CORRUPTED);
				 }
				 
				 Level nl = Level.valueOfIgnoreCase(difficulty);
				 if(nl == null) {
					 throw new RecordException(Messages.RECORD_FILE_CORRUPTED);
				 }
				 
				 
				 if(level.equals(nl)){
					 found = true;
					 if(score > record) {
						 line = difficulty + ":" + score;
					 }
				 }
				 
				 list.add(line);
				 lineNum++;
			}
			if(!found && score > 0) {
				list.add(level.toString() + ":"+ score);
			} 
			
		}catch(IOException ioe) {
			throw new RecordException(ioe);
		}catch(NumberFormatException nfe) {
			throw new RecordException(nfe);
		}
		
		try (BufferedWriter wr = new BufferedWriter((new FileWriter(file)));){	
			for(int i =0; i < list.size();i++) {
				wr.write(list.get(i));
				wr.newLine();
			}			
		}catch(IOException ioe) {
			throw new RecordException(ioe);
		}
	}
	
	
	
	@Override
	public int getRecord(Level level) throws RecordException{
		try (Scanner s = new Scanner(new BufferedReader(new FileReader(file)))){
			
			boolean found = false;
			
		
			while (s.hasNextLine()) {
			 	String line = s.nextLine();
			 	int index = line.indexOf(":");
			 
			 	if (index == -1) {
                    	throw new RecordException();
                	}
			 
			 	String difficulty = line.substring(0, index);
			 	int record = Integer.parseInt(line.substring(index+1));
			 
			 	if(level.equals(Level.valueOfIgnoreCase(difficulty))) {
				 	found = true;
				 	return record;
			 	}
			 	
			}
			return 0;
		}catch(IOException ioe) {
			throw new RecordException(ioe);
		}catch(RecordException re) {
			throw new RecordException(re);
		}

	}

	@Override
	public String showRecord(Level level) throws RecordException{
		// TODO Auto-generated method stub
		try {
			int lvl = this.getRecord(level);
			String result = Messages.RECORD.formatted(level.toString(), lvl);
			return result;
		}catch(RecordException re) {
			throw re;
		}
	}
	
	
	
	
}

