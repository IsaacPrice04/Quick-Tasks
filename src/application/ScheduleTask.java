package application;


import java.util.ArrayList;
import java.io.*;

public class ScheduleTask {
	

	

	    private ArrayList<Tasks> tasks;
	    private final String FILE_NAME = "tasks.dat";

	    public ScheduleTask() {
	        tasks = new ArrayList<>();
	        loadTasks();
	    }

	    public void addTask(Tasks task) {
	        tasks.add(task);
	        saveTasks();
	    }

	    public ArrayList<Tasks> getTasks() {
	        return tasks;
	    }

	    public void removeTask(String id) {
	        tasks.removeIf(task -> task.getId().equals(id));
	        
	        saveTasks();
	    }
	    public void saveTaks() {
	    	try(ObjectOutputStream output = 
	    			new ObjectOutputStream(
	    					new FileOutputStream(FILE_NAME))){
	    		output.writeObject(tasks);
	    		
	    		System.out.println("Tasks save successfully.");
	    	}catch(IOException e) {
	    		System.out.println("Error saving tasks: "+ e.getMessage());
	    	}
	    }
	    
	    public void saveTasks() {
	    	try(ObjectOutputStream output = 
	    			new ObjectOutputStream(
	    					new FileOutputStream(FILE_NAME))){
	    		output.writeObject(tasks);
	    		System.out.println("Tasks saved successfully.");
	    		
	    	}catch (IOException e) {
	    		System.out.println("Error sacing tasks: " + e.getMessage());
	    	}
	    }
	    @SuppressWarnings("unchecked")
	    public void loadTasks() {
	    	File file = new File(FILE_NAME);
	    	
	    	if(!file.exists()) {
	    		return;
	    	}
	    	try(ObjectInputStream input =
	    			new ObjectInputStream(
	    					new FileInputStream(file))){
	    		tasks = (ArrayList<Tasks>)input.readObject();
	    		System.out.println("Tasks loaded successfully.");
	    		
	    	}catch(IOException | ClassNotFoundException e) {
	    		System.out.println("Error loading tasks: " + e.getMessage());
	    	}
	    }
	   
	}


