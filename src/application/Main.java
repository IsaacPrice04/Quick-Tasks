package application;
import javax.swing.*;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.DayOfWeek;



import java.awt.*;
public class Main {
	
	
	
	private JFrame frame;
	private JTextField taskField;
	private JTextField timeField;
	private JTextField dayField;
	private JTextField routineField;
	private JTextField monthField;
	private JTextField yearField;
	private JTextArea suggestedSchdedule;
	private String backgroundColorField = "black";
	private JLabel monthHeader;
	private JButton[] calendarButtons = new JButton[42];
	private JButton leftArrow = new JButton("<");
	private JButton rightArrow = new JButton(">");
	
	
	public Main() {
		
		//sets the current month and year DONT FORGET to CHANGE TO USER INPUT LATER
		 int year = 2026;
	     int month = 12;
		
		
		frame = new JFrame("QuickTasks");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setSize(550, 650);
	    frame.setLocationRelativeTo(null);
	    frame.setBackground(Color.BLACK);
	    
	    frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
	    
	    frame.setVisible(true);
	    
	    //brings in the main panel for view 
	    JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        mainPanel.setBackground(Color.black);
        
        
       
       
        
       
     // Create calendar panel
       JPanel calendarPanel = new JPanel();
        calendarPanel.setLayout(new GridLayout(6, 7));

        // Create the 42 calendar buttons
        for (int i = 0; i < 42; i++) {

            calendarButtons[i] = new JButton();
            calendarButtons[i].setHorizontalAlignment(SwingConstants.LEFT);
            calendarButtons[i].setVerticalAlignment(SwingConstants.TOP);

            calendarPanel.add(calendarButtons[i]);
        }
        
        
        
        // Create weekday header panel
        JPanel weekdayPanel = new JPanel(new GridLayout(1, 7));

        String[] weekdays = {
            "Sunday", "Monday", "Tuesday",
            "Wednesday", "Thursday", "Friday", "Saturday"
        };
        
        
        
        
        monthHeader = new JLabel("December 2026", SwingConstants.CENTER);

        monthHeader.setFont(new Font("Arial", Font.BOLD, 24));

        monthHeader.setBorder(
            BorderFactory.createEmptyBorder(10, 0, 15, 0)
           
        );
        
        
        
        
        // Add weekday names
        for (String weekday : weekdays) {

            JLabel label = new JLabel(weekday, SwingConstants.CENTER);

            weekdayPanel.add(label);
        

        // Populate the calendar AFTER creating the buttons
        updateCalendar(2026, 12);

    
     // Create a panel to hold the header and calendar
        JPanel calendarContainer = new JPanel(new BorderLayout());

     // Create a panel for the month header and weekdays
        JPanel topPanel = new JPanel(new BorderLayout());

        // Add month name
        topPanel.add(monthHeader, BorderLayout.NORTH);

        // Add weekday names
        topPanel.add(weekdayPanel, BorderLayout.SOUTH);

        // Add top panel and calendar panel
        calendarContainer.add(topPanel, BorderLayout.NORTH);

        calendarContainer.add(calendarPanel, BorderLayout.CENTER);
       

        // Add everything to main panel
        mainPanel.add(calendarContainer, BorderLayout.CENTER);
        frame.add(mainPanel);
        
        
        
        
}
    }
        
        	
        


       

        
        
        
	//This method handles updating the calendar 
	private void updateCalendar(int year, int month) {

	    YearMonth yearMonth = YearMonth.of(year, month);
	    monthHeader.setText(yearMonth.getMonth() + " " + year);
	   

	      
	    // brings in the days of the month
	    int daysInMonth = yearMonth.lengthOfMonth();
	    
	    //sets the starting day
	    int startingDay = yearMonth.atDay(1).getDayOfWeek().getValue() % 7;

	    int day = 1;
	    //for loop here to iterate through all of the days and weeks
	    for (int i = 0; i < 42; i++) {

	        if (i >= startingDay && day <= daysInMonth) {

	            calendarButtons[i].setText(String.valueOf(day));

	            day++;

	        } else {
	        	//this sets empty text on the days that aren't numbered in the month
	            calendarButtons[i].setText("");
	        }
	    }
	}
	
	
	
	public static void main(String[] args) {
		
		SwingUtilities.invokeLater(() -> new Main());

	}

}
