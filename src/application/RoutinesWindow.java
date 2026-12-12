package application;

import java.awt.BorderLayout;
import java.awt.Font;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class RoutinesWindow {
public RoutinesWindow() {
		
		JFrame frame = new JFrame("QuickTasks - Routines");

		frame.setSize(600, 450);
		frame.setLocationRelativeTo(null);
		frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

		JPanel panel = new JPanel(new BorderLayout());

		JLabel title = new JLabel("Routines", SwingConstants.CENTER);
		title.setFont(new Font("Arial", Font.BOLD, 24));

		panel.add(title, BorderLayout.NORTH);

		frame.add(panel);
		frame.setVisible(true);
		}
}
