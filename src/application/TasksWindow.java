package application;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.UUID;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.*;

public class TasksWindow {
	
	private JTextField titleField;
	private JTextField locationField;
	private JButton saveButton;
	private ScheduleTask scheduleTask = new ScheduleTask();
	private JTextField submitTitleField;
	private JPanel taskListPanel;
	
		
		

	
	
	public TasksWindow(ScheduleTask scheduleTask) {
		this.scheduleTask = scheduleTask;
	
		
		JFrame frame = new JFrame("QuickTasks - Settings");

		frame.setSize(600, 450);
		frame.setLocationRelativeTo(null);
		frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

		
		//Main panel
		JPanel panel = new JPanel(new BorderLayout());

		
		//Window title
		JLabel title = new JLabel("Tasks", SwingConstants.CENTER);
		title.setFont(new Font("Arial", Font.BOLD, 24));

		panel.add(title, BorderLayout.NORTH);
		
		
		//TaskListPanel
		taskListPanel = new JPanel();
		taskListPanel.setLayout(new BoxLayout(taskListPanel,BoxLayout.Y_AXIS));
		JScrollPane scrollPane  = new JScrollPane(taskListPanel);
		panel.add(scrollPane,BorderLayout.CENTER);

		// Input panel
		JPanel inputPanel = new JPanel(new GridLayout(3,2,10,10));
		
		titleField = new JTextField();
		locationField = new JTextField();
		saveButton = new JButton("Save");
		
		
		inputPanel.add(new JLabel("Task Name:"));
		inputPanel.add(titleField);
		inputPanel.add(new JLabel("Location:"));
		inputPanel.add(locationField);
		inputPanel.add(new JLabel(""));
		inputPanel.add(saveButton);
		panel.add(inputPanel,BorderLayout.SOUTH);
		
		
	
		
		
		saveButton.addActionListener(e -> {

		    String taskTitle = titleField.getText().trim();
		    String location = locationField.getText().trim();

		    // Validate input
		    if (taskTitle.isEmpty()) {
		        JOptionPane.showMessageDialog(
		            null,
		            "Please enter a task title."
		        );
		        return;
		    }

		    // Create task
		    Tasks task = new Tasks();

		    task.setTitle(taskTitle);
		    task.setLocation(location);
		    task.setId(UUID.randomUUID().toString());

		    // Store task
		    scheduleTask.addTask(task);
		    refreshTaskList();

		    JOptionPane.showMessageDialog(
		        null,
		        "Task successfully saved!"
			);
		    
		    titleField.setText("");
		    locationField.setText("");
		    
		    
		   
		    
			});
		
		
		
		
		frame.add(panel);
		refreshTaskList();
		frame.setVisible(true);
		
		
		

		}
	
	private void refreshTaskList() {
		taskListPanel.removeAll();
		
		for(Tasks task : scheduleTask.getTasks()) {
			
			JPanel taskPanel = new JPanel( new BorderLayout());
			
			JLabel taskInfo = new JLabel(task.getTitle() + "-" +task.getLocation());
			  taskPanel.add(taskInfo,BorderLayout.CENTER);
			  
			  JButton deleteButton = new JButton("Delete");
			  deleteButton.addActionListener(e->{
				  int confirm = JOptionPane.showConfirmDialog(taskPanel,
						  "Are you sure you want to delete"
				  + task.getTitle()+"?",
				  "Delete Task",
				  JOptionPane.YES_NO_OPTION);
				  if(confirm == JOptionPane.YES_OPTION) {
					  scheduleTask.removeTask(task.getId());
					  refreshTaskList();
				  }
			  });
			  
			  taskPanel.add(deleteButton,BorderLayout.EAST);
			  taskPanel.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
			  
			  taskPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE,50));
			  taskListPanel.add(taskPanel);
		}
		taskListPanel.revalidate();
		taskListPanel.repaint();
	}
	public TasksWindow() {
		this(new ScheduleTask());
	}

}
