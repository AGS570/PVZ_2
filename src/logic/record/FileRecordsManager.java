package logic.record;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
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
	ArrayList<String> list;
	public FileRecordsManager(String file) {
		this.file = file;
		list = new ArrayList<String>();
	}
	
	public FileRecordsManager() {
		this.file = "PVZ_2/src/record.txt"; //Provisional, luego cambiar la ruta a record.txt y crear el archivo pinchando desde el proyecto
		list = new ArrayList<String>();
	}
	
	
	
	@Override
	public void saveRecord(Level level, int score) throws RecordException{
		
		 File file = new File(this.file);

		    if (!file.exists() ) {
		        throw new RecordException(Messages.RECORD_FILE_NOT_FOUND.formatted(this.file));
		    }
			if ( !file.canWrite()) {
		        throw new RecordException(Messages.RECORD_FILE_NOT_WRITABLE.formatted(this.file));
		    }
		///-------------------------------------
		try (BufferedWriter wr = new BufferedWriter((new FileWriter(file)));){	
			String newLine;
			boolean found = false;
			for(int i =0; i < list.size();i++) {
				int index = list.get(i).indexOf(":");
				 String difficulty = list.get(i).substring(0, index);
				 int record = Integer.parseInt(list.get(i).substring(index+1));
				 
				 newLine = list.get(i);
				 
				 if(level.equals(Level.valueOfIgnoreCase(difficulty))) {
					 found = true;
					 if(score > record) {
						 newLine = difficulty + ":" + score;
						 list.set(i, newLine);
					 }else {
						 newLine = list.get(i);
					 }
				 }else {
					 newLine = list.get(i);
				 }
				wr.write(newLine);
				wr.newLine();
			}
			if(!found && score != 0) {
				String line = level.toString() + ":" + score;
				wr.write(line);
				wr.newLine();
			}
		} catch (IOException|NumberFormatException ex) {
			throw new RecordException(ex);
		}
	}
	
	
	


	@Override
	public String showRecord(Level level) throws RecordException{
		try {
			int lvl = this.getRecord(level);
			String result = Messages.RECORD.formatted(level.toString(), lvl);
			return result;
		}catch(RecordException re) {
			throw re;
		}
	}

	@Override
	public void loadRecord(String fileName) throws RecordException{
		 File file = new File(this.file);
		 if (!file.exists() ) {
		        throw new RecordException(Messages.RECORD_FILE_NOT_FOUND.formatted(this.file));
		    }
			if ( !file.canRead()) {
		        throw new RecordException(Messages.RECORD_FILE_NOT_READABLE.formatted(this.file));
		    }
		
		try (Scanner s = new Scanner(new BufferedReader(new FileReader(this.file)))) {	
			
			int lineNum =1;
			while (s.hasNextLine()) {
				 String line = s.nextLine();
				 int index = line.indexOf(":");
				 
				 if (index == -1  ||index != line.lastIndexOf(":")) {
	                    throw new RecordException(Messages.RECORD_FILE_CORRUPTED .formatted(file,line));
	             }
				 
				 String difficulty = line.substring(0, index);
				 int record =-1;
				 
				 try {
					 
						record = Integer.parseInt(line.substring(index+1));
				 }catch(NumberFormatException ex) {
					 throw new RecordException(Messages.RECORD_FILE_CORRUPTED.formatted(file,line)+" " + ex.getMessage(),ex);
				 }
				 if(record < 0) {
					 throw new RecordException(Messages.RECORD_FILE_CORRUPTED .formatted(file,line));
				 }
				 
				 Level nl = Level.valueOfIgnoreCase(difficulty);
				 if(nl == null) {
					 throw new RecordException(Messages.RECORD_FILE_CORRUPTED .formatted(file,line));
				 }
				 
				 
				 list.add(line);
				 lineNum++;
			}
			
			
		}catch(IOException|NumberFormatException ex) {
			throw new RecordException(Messages.RECORD_FILE_CORRUPTED+" " + ex.getMessage(),ex);
		}
	}
	
	
	
	public int getRecord(Level level) throws RecordException{
		for(String line: list) {
			int index = line.indexOf(":");
			String difficulty = line.substring(0, index);
			 int record = Integer.parseInt(line.substring(index+1));
			 
			 if(record < 0) {
				 throw new RecordException(Messages.RECORD_FILE_CORRUPTED.formatted(this.file, line));
			 }
			 
			 Level nl = Level.valueOfIgnoreCase(difficulty);
			 if(nl == null) {
				 throw new RecordException(Messages.RECORD_FILE_CORRUPTED.formatted(this.file, line));
			 }
			 
			 if(level.equals(nl)) {
				 return record;
			 }
		}
		return 0;
		
	}
	
}

