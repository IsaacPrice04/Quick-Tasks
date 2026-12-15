package application;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

public class RoutinesWindow {
	private ScheduleRoutine scheduleRoutines = new ScheduleRoutine();
	private JTextField titleField;
	private JTextField locationField;
	private JButton saveButton;
	
	
	
	
public RoutinesWindow(ScheduleRoutine scheduleRoutines) {
		this.scheduleRoutines = scheduleRoutines;
		
		JFrame frame = new JFrame("QuickTasks - Routines");

		frame.setSize(600, 450);
		frame.setLocationRelativeTo(null);
		frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

		JPanel panel = new JPanel(new BorderLayout());

		JLabel title = new JLabel("Routines", SwingConstants.CENTER);
		title.setFont(new Font("Arial", Font.BOLD, 24));

		panel.add(title, BorderLayout.NORTH);

		
		
		
		JPanel inputPanel = new JPanel(new GridLayout(0,2,10,10));
		
		titleField = new JTextField();
		locationField = new JTextField();
		saveButton = new JButton("Save Routine");
		
		
		
		inputPanel.add(new JLabel("Routine Name:"));
		inputPanel.add(titleField);
		inputPanel.add(new JLabel("Location:"));
		inputPanel.add(locationField);
		inputPanel.add(new JLabel("Start Time:"));
		
		
		inputPanel.add(new JLabel(""));
		inputPanel.add(saveButton);
		panel.add(inputPanel,BorderLayout.SOUTH);
		frame.add(panel);
		frame.setVisible(true);
		
		}
}
