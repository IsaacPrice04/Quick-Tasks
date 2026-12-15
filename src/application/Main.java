package application;
import javax.swing.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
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
	private JLabel sideBarField;
	private JButton[] sideBarButtons = new JButton[7];
	private int currentYear = 2026;
	private int currentMonth = 12;
	private ScheduleTask scheduleTask = new ScheduleTask();
	private ScheduleRoutine scheduleRoutine = new ScheduleRoutine();
	private EventManager eventManager = new EventManager();
	
	private ScheduleEngine scheduleEngine = new ScheduleEngine(eventManager);
	
	
	
	EventManager manager = new EventManager();
	ScheduleEngine engine = new ScheduleEngine(manager);
	
	public Main() {
		
   
    frame = new JFrame("QuickTasks");
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setSize(550, 650);
    frame.setLocationRelativeTo(null);
    frame.setExtendedState(JFrame.MAXIMIZED_BOTH);

    // Main panel
    JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
    mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
    mainPanel.setBackground(Color.BLACK);

    // Calendar panel
    JPanel calendarPanel = new JPanel(new GridLayout(6, 7));
    

    for (int i = 0; i < 42; i++) {
        calendarButtons[i] = new JButton();
        calendarButtons[i].setHorizontalAlignment(SwingConstants.LEFT);
        calendarButtons[i].setVerticalAlignment(SwingConstants.TOP);
        calendarButtons[i].setMargin(new Insets(8, 8, 0, 0));
        calendarPanel.add(calendarButtons[i]);
    }

    
    
    
    
    // Weekday Panel
    JPanel weekdayPanel = new JPanel(new GridLayout(1, 7));
   

    String[] weekdays = {
        "Sunday", "Monday", "Tuesday",
        "Wednesday", "Thursday", "Friday", "Saturday"
    };

    for (String weekday : weekdays) {
        JLabel label = new JLabel(weekday, SwingConstants.CENTER);
        weekdayPanel.add(label);
    }

    
    
    
    
    // Month header
    monthHeader = new JLabel("", SwingConstants.CENTER);
    monthHeader.setFont(new Font("Arial", Font.BOLD, 24));
    monthHeader.setBorder(BorderFactory.createEmptyBorder(10, 0, 15, 0));
    JPanel monthNavigationPanel = new JPanel(new FlowLayout(FlowLayout.CENTER,15,10));
    leftArrow.setText("<");
    rightArrow.setText(">");
    
    leftArrow.setFocusPainted(false);
    rightArrow.setFocusPainted(false);
    
    monthNavigationPanel.add(leftArrow,BorderLayout.WEST);
    monthNavigationPanel.add(monthHeader,BorderLayout.CENTER);
    monthNavigationPanel.add(rightArrow,BorderLayout.EAST);
    
    leftArrow.addActionListener(e -> {
    	currentMonth--;
    	if(currentMonth < 1) {
    		currentMonth = 12;
    		currentYear--;
    	}
    	updateCalendar(currentYear,currentMonth);
    	});
    rightArrow.addActionListener(e -> {
    	currentMonth++;
    	if(currentMonth > 12) {
    		currentMonth = 1;
    		currentYear++;
    	}
    	updateCalendar(currentYear,currentMonth);
    	});
    	
    
    	
	
    
    
    // Sidebar panel
    JPanel sideBarPanel = new JPanel(new BorderLayout());
    sideBarPanel.setPreferredSize(new Dimension(140, 0));

    // Sidebar heading
    sideBarField = new JLabel("QT", SwingConstants.CENTER);
    sideBarField.setFont(new Font("Arial", Font.BOLD, 20));
    sideBarField.setBorder(BorderFactory.createEmptyBorder(15, 5, 15, 5));

    sideBarPanel.add(sideBarField, BorderLayout.NORTH);

    // Panel to hold sidebar buttons vertically
    JPanel sideButtonPanel = new JPanel(new GridLayout(7, 1, 0, 2));
    sideButtonPanel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

    String[] sidebarOptions = {
        "Tasks",
        "Schedule",
        "Routines",
        "Reminders",
        "Search",
        "Inbox",
        "Settings"
    };
    // for loop to create the side bar buttons
    for (int i = 0; i < 7; i++) {
        sideBarButtons[i] = new JButton(sidebarOptions[i]);

        sideBarButtons[i].setHorizontalAlignment(SwingConstants.LEFT);
        sideBarButtons[i].setFocusPainted(false);
        sideBarButtons[i].setBorderPainted(true);
        sideBarButtons[i].setContentAreaFilled(false);
        sideBarButtons[i].setMargin(new Insets(5, 10, 5, 5));
        sideBarButtons[i].setFont(new Font("Arial", Font.PLAIN, 13));

     // Makes the button respond when clicked, Change actions later.
     sideBarButtons[i].addActionListener(e -> {
         String buttonName = e.getActionCommand();
          if(buttonName.equals("Reminders")) {
        	  new RemindersWindow();
          }
          if(buttonName.equals("Tasks")) {
        	  new TasksWindow(scheduleTask);
          }
          if(buttonName.equals("Schedule")) {
        	  new ScheduleWindow(eventManager);
          }
          if(buttonName.equals("Routines")) {
        	  new RoutinesWindow(scheduleRoutine);
          }
          if(buttonName.equals("Search")) {
        	  new Search();
          }
          if(buttonName.equals("Inbox")) {
        	  new Inbox();
          }
          if(buttonName.equals("Settings")) {
        	  new Settings();
          }
         
         });

     sideButtonPanel.add(sideBarButtons[i]);
    }
    sideBarPanel.add(sideButtonPanel, BorderLayout.CENTER);

    
 // Weekdays and calendar together
    JPanel calendarContent = new JPanel(new BorderLayout());

    calendarContent.add(weekdayPanel, BorderLayout.NORTH);
    calendarContent.add(calendarPanel, BorderLayout.CENTER);
    //Calendar container
    JPanel calendarContainer = new JPanel(new BorderLayout());

    calendarContainer.add(monthNavigationPanel, BorderLayout.NORTH);
    calendarContainer.add(calendarContent, BorderLayout.CENTER);
    calendarContainer.add(sideBarPanel, BorderLayout.WEST);
  

   

    // Add calendar to main panel
    mainPanel.add(calendarContainer, BorderLayout.CENTER);

    // Add main panel to frame
    frame.add(mainPanel);

    // Populate calendar
    updateCalendar(currentYear, currentMonth);

    // Display frame 
    frame.setVisible(true);
}
  
    
        
        	
        


       

        
        
        
	//This method handles updating the calendar 
	private void updateCalendar(int year, int month) {

	    YearMonth yearMonth = YearMonth.of(year, month);
	    monthHeader.setText(yearMonth.getMonth() + " " + year);
	    sideBarField.setText("QT");

	      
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

