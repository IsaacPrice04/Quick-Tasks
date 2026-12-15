package application;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

public class ScheduleRoutine {
	 private ArrayList<Routines> routines;
	    private final String FILE_NAME = "Routines.dat";

	    public ScheduleRoutine() {
	        routines = new ArrayList<>();
	        loadRoutines();
	    }

	    public void addRoutine(Routines routine) {
	        routines.add(routine);
	        saveRoutines();
	    }

	    public ArrayList<Routines> getRoutines() {
	        return routines;
	    }

	    public void removeRoutines(String id) {
	       routines.removeIf(task -> task.getId().equals(id));
	        
	        saveRoutines();
	    }
	   
	    public void saveRoutines() {
	    	try(ObjectOutputStream output = 
	    			new ObjectOutputStream(
	    					new FileOutputStream(FILE_NAME))){
	    		output.writeObject(routines);
	    		System.out.println("Tasks saved successfully.");
	    		
	    	}catch (IOException e) {
	    		System.out.println("Error sacing tasks: " + e.getMessage());
	    	}
	    }
	    @SuppressWarnings("unchecked")
	    public void loadRoutines() {
	    	File file = new File(FILE_NAME);
	    	
	    	if(!file.exists()) {
	    		return;
	    	}
	    	try(ObjectInputStream input =
	    			new ObjectInputStream(
	    					new FileInputStream(file))){
	    		routines = (ArrayList<Routines>)input.readObject();
	    		System.out.println("Tasks loaded successfully.");
	    		
	    	}catch(IOException | ClassNotFoundException e) {
	    		System.out.println("Error loading tasks: " + e.getMessage());
	    	}
	    }
	   
	



}
