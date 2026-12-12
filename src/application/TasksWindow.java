package application;
import java.time.format.DateTimeFormatter;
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

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
public class TasksWindow {
	
	private JTextField titleField;
	private JTextField locationField;
	private JButton saveButton;
	private ScheduleTask scheduleTask = new ScheduleTask();
	private JTextField submitTitleField;
	private JPanel taskListPanel;
	private JComboBox<String> startTimeBox;
	private JComboBox<String> endTimeBox;
		
		

	public String[] generateTime(){
		String[] times = new String[1440];
		
		DateTimeFormatter formatter = 
				DateTimeFormatter.ofPattern("h:mm a");
		LocalTime time = LocalTime.MIDNIGHT;
		
		for(int i = 0; i < 1440;i++ ) {
			times[i] = time.format(formatter);
			time = time.plusMinutes(1);
		}
		return times;
	}

	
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
		String[] times = generateTime();
		startTimeBox = new JComboBox<>(times);
		endTimeBox = new JComboBox<>(times);
		saveButton = new JButton("Save");
		
		
		inputPanel.add(new JLabel("Task Name:"));
		inputPanel.add(titleField);
		inputPanel.add(new JLabel("Location:"));
		inputPanel.add(locationField);
		inputPanel.add(new JLabel("Start Time:"));
		inputPanel.add(startTimeBox);
		inputPanel.add(new JLabel("End Time:"));
		inputPanel.add(endTimeBox);
		inputPanel.add(new JLabel(""));
		inputPanel.add(saveButton);
		panel.add(inputPanel,BorderLayout.SOUTH);
		
		
	
		
		
		saveButton.addActionListener(e -> {

		    String taskTitle = titleField.getText().trim();
		    String location = locationField.getText().trim();
		    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("h:mm a",java.util.Locale.US);
		    
		    LocalTime startTime = LocalTime.parse((String)startTimeBox.getSelectedItem(),formatter);
		    LocalTime endTime = LocalTime.parse((String)endTimeBox.getSelectedItem(),formatter);
		    
		    LocalDate today = LocalDate.now();
		    LocalDateTime startDateTime = today.atTime(startTime);
		    LocalDateTime endDateTime = today.atTime(endTime);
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
		    task.setStartTime(startDateTime);
		    task.setEndTime(endDateTime);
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
			
			JLabel taskInfo = new JLabel( task.getTitle() + 
					" Location:  " +
					task.getLocation()+
					"Start time:"+
					task.getStartTime()+
					"End time:"+
					task.getEndTime());
			  taskPanel.add(taskInfo,BorderLayout.CENTER);
			  
			  JButton deleteButton = new JButton("Delete");
			  deleteButton.addActionListener(e->{
				  int confirm = JOptionPane.showConfirmDialog(taskPanel,
						  "Are you sure you want to delete "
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
