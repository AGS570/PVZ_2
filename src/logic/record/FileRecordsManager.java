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
	ArrayList<Record> list;
	public FileRecordsManager(String file) {
		this.file = file;
		list = new ArrayList<Record>();
	}
	
	public FileRecordsManager() {
		this.file = "record.txt"; //Provisional, luego cambiar la ruta a record.txt y crear el archivo pinchando desde el proyecto
		list = new ArrayList<Record>();
	}
	
	
	
	@Override
	public void saveRecord(Level level, int score) throws RecordException{
		
		if (score <= getRecord(level)) return;
		
		 File file = new File(this.file);

		    if (!file.exists() ) {
		        throw new RecordException(Messages.RECORD_FILE_NOT_FOUND.formatted(this.file));
		    }
			if ( !file.canWrite()) {
		        throw new RecordException(Messages.RECORD_FILE_NOT_WRITABLE.formatted(this.file));
		    }
		///-------------------------------------
			Record r = findRecord(level);
			if (r != null) {
			    r.update(score);
			} else if (score != 0) {
			    list.add(new Record(level, score));
			}

			try (BufferedWriter wr = new BufferedWriter(new FileWriter(file))) {
			    for (Record record : list) {
			        wr.write(record.toString());
			        wr.newLine();
			    }
			} catch (IOException ex) {
			    throw new RecordException(ex);
			}
	}
	
	
	


	@Override
	public String showRecord(Level level) throws RecordException {
	    return Messages.RECORD.formatted(level.toString(), getRecord(level));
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
			    while (s.hasNextLine()) {
			        list.add(parseRecord(s.nextLine()));
			    }
			} catch (IOException ex) {
			    throw new RecordException(Messages.RECORD_FILE_CORRUPTED + " " + ex.getMessage(), ex);
			}
	}
	
	
	
	// Convierte una línea "NIVEL:puntos" en un Record
	private Record parseRecord(String line) throws RecordException {
	    String[] parts = line.split(":", -1);
	    if (parts.length != 2) {
	        throw new RecordException(Messages.RECORD_FILE_CORRUPTED.formatted(file, line));
	    }

	    int score;
	    try {
	        score = Integer.parseInt(parts[1]);
	    } catch (NumberFormatException ex) {
	        throw new RecordException(Messages.RECORD_FILE_CORRUPTED.formatted(file, line) + " " + ex.getMessage(), ex);
	    }

	    Level level = Level.valueOfIgnoreCase(parts[0]);
	    if (score < 0 || level == null) {
	        throw new RecordException(Messages.RECORD_FILE_CORRUPTED.formatted(file, line));
	    }
	    return new Record(level, score);
	}

	// Devuelve el Record del nivel, o null si no hay
	private Record findRecord(Level level) {
	    for (Record r : list) {
	        if (r.isLevel(level)) return r;
	    }
	    return null;
	}

	// Puntuación récord del nivel (0 si no hay)
	public int getRecord(Level level) {
	    Record r = findRecord(level);
	    return r == null ? 0 : r.getRecord();
	}
	
}

