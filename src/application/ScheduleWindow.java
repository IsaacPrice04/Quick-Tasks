package application;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.*;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;

public class ScheduleWindow {



    private EventManager eventManager;

    private JFrame frame;
    private JPanel calendarPanel;
    private JPanel eventPanel;

    private JLabel monthLabel;

    private YearMonth currentMonth;
    private LocalDate selectedDate;

    public ScheduleWindow(EventManager eventManager) {

        this.eventManager = eventManager;

        currentMonth = YearMonth.now();
        selectedDate = LocalDate.now();

        frame = new JFrame("QuickTasks - Schedule");
        frame.setSize(850, 600);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));

        // Top navigation
        JPanel navigationPanel = new JPanel(new BorderLayout());

        JButton previousButton = new JButton("<");
        JButton nextButton = new JButton(">");

        monthLabel = new JLabel("", SwingConstants.CENTER);
        monthLabel.setFont(new Font("Arial", Font.BOLD, 22));

        previousButton.addActionListener(e -> {
            currentMonth = currentMonth.minusMonths(1);
            refreshCalendar();
        });

        nextButton.addActionListener(e -> {
            currentMonth = currentMonth.plusMonths(1);
            refreshCalendar();
        });

        navigationPanel.add(previousButton, BorderLayout.WEST);
        navigationPanel.add(monthLabel, BorderLayout.CENTER);
        navigationPanel.add(nextButton, BorderLayout.EAST);

        mainPanel.add(navigationPanel, BorderLayout.NORTH);

        // Calendar grid
        calendarPanel = new JPanel(new GridLayout(0, 7, 5, 5));

        mainPanel.add(calendarPanel, BorderLayout.CENTER);

        // Selected day's events
        eventPanel = new JPanel();
        eventPanel.setLayout(
            new BoxLayout(eventPanel, BoxLayout.Y_AXIS)
        );

        JScrollPane eventScroll = new JScrollPane(eventPanel);
        eventScroll.setPreferredSize(
            new java.awt.Dimension(250, 0)
        );

        mainPanel.add(eventScroll, BorderLayout.EAST);

        frame.add(mainPanel);

        refreshCalendar();
        refreshEvents();

        frame.setVisible(true);
    }

    private void refreshCalendar() {

        calendarPanel.removeAll();

        monthLabel.setText(
            currentMonth.format(
                DateTimeFormatter.ofPattern("MMMM yyyy")
            )
        );

        String[] days = {
            "Sun", "Mon", "Tue", "Wed",
            "Thu", "Fri", "Sat"
        };

        for (String day : days) {
            JLabel label = new JLabel(day, SwingConstants.CENTER);
            label.setFont(new Font("Arial", Font.BOLD, 14));
            calendarPanel.add(label);
        }

        LocalDate firstDay = currentMonth.atDay(1);

        int startingDay =
            firstDay.getDayOfWeek().getValue() % 7;

        for (int i = 0; i < startingDay; i++) {
            calendarPanel.add(new JLabel(""));
        }

        for (int day = 1;
             day <= currentMonth.lengthOfMonth();
             day++) {

            LocalDate date = currentMonth.atDay(day);

            JButton dayButton = new JButton(
                String.valueOf(day)
            );

            if (date.equals(selectedDate)) {
                dayButton.setFont(
                    new Font("Arial", Font.BOLD, 16)
                );
            }

            dayButton.addActionListener(e -> {
                selectedDate = date;
                refreshCalendar();
                refreshEvents();
            });

            calendarPanel.add(dayButton);
        }

        calendarPanel.revalidate();
        calendarPanel.repaint();
    }

    private void refreshEvents() {

        eventPanel.removeAll();

        JLabel heading = new JLabel(
            "Events - " + selectedDate
        );

        heading.setFont(
            new Font("Arial", Font.BOLD, 16)
        );

        eventPanel.add(heading);

        List<Tasks> events =
            eventManager.getEventsForDate(selectedDate);

        if (events.isEmpty()) {
            eventPanel.add(new JLabel("No scheduled events."));
        }

        DateTimeFormatter timeFormat =
            DateTimeFormatter.ofPattern("h:mm a");

        for (Tasks task : events) {

            String start = task.getStartTime()
                .format(timeFormat);

            String end = task.getEndTime()
                .format(timeFormat);

            JLabel eventLabel = new JLabel(
                "<html><b>" + task.getTitle() +
                "</b><br>" + start + " - " + end +
                "<br>" + task.getLocation() +
                "</html>"
            );

            eventPanel.add(eventLabel);
            eventPanel.add(new JLabel(" "));
        }

        eventPanel.revalidate();
        eventPanel.repaint();
    }

    public void refreshWindow() {
        refreshCalendar();
        refreshEvents();
    }
}



