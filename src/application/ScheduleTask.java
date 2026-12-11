package application;


import java.util.ArrayList;

public class ScheduleTask {
	

	

	    private ArrayList<Tasks> tasks;

	    public ScheduleTask() {
	        tasks = new ArrayList<>();
	    }

	    public void addTask(Tasks task) {
	        tasks.add(task);
	    }

	    public ArrayList<Tasks> getTasks() {
	        return tasks;
	    }

	    public void removeTask(String id) {
	        tasks.removeIf(task -> task.getId().equals(id));
	    }
	    
	   
	}


