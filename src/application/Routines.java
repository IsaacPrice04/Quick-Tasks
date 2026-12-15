package application;

import java.awt.BorderLayout;
import java.awt.Font;
import java.io.Serializable;
import java.util.ArrayList;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class Routines implements Serializable {
	private static final long serialVersionUID = 1L;
	private String title,id;
	private ArrayList<Tasks> tasks;
	
	
	
	public Routines(String id,String title) {
		this.id = id;
		this.title = title;
		
		tasks = new ArrayList<>();
	}
	
	public void addTasks(Tasks task) {
		tasks.add(task);
	}
	public void removeTask(String id ) {
		tasks.removeIf(task -> task.getId().equals(id));
	}
	public String getId() {
		return id;
	}
	public String getTitle() {
		return title;
	}
	public ArrayList<Tasks>getTasks(){
		return tasks;
	}
	public void setTitle(String title) {
		this.title = title;
	}

}
