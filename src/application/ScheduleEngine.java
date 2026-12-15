
package application;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ScheduleEngine {

    private EventManager eventManager;

    private static final int SEARCH_INTERVAL_MINUTES = 15;

    private static final LocalTime DAY_START =
            LocalTime.of(6, 0);

    private static final LocalTime DAY_END =
            LocalTime.of(22, 0);

    public ScheduleEngine(EventManager eventManager) {
        this.eventManager = eventManager;
    }

    // Schedule one task
    public boolean scheduleTask(Tasks task,
                                LocalDate startingDate,
                                int daysToSearch) {

        if (task == null || startingDate == null ||
            daysToSearch < 1) {
            return false;
        }

        if (!task.isFlexible()) {
            // Fixed events keep their original start and end times.
            return eventManager.addEvent(task);
        }

        int duration = getDuration(task);

        if (duration <= 0) {
            return false;
        }

        // First search the preferred time window.
        if (task.getPreferredStartTime() != null &&
            task.getPreferredEndTime() != null) {

            if (findAvailableSlot(task, startingDate,
                    daysToSearch, duration,
                    task.getPreferredStartTime(),
                    task.getPreferredEndTime())) {
                return true;
            }
        }

        // If no preferred slot exists, search the broader day.
        return findAvailableSlot(task, startingDate,
                daysToSearch, duration, DAY_START, DAY_END);
    }

    // Search for an available time slot.
    private boolean findAvailableSlot(Tasks task,
                                      LocalDate startingDate,
                                      int daysToSearch,
                                      int duration,
                                      LocalTime windowStart,
                                      LocalTime windowEnd) {

        if (!windowEnd.isAfter(windowStart)) {
            return false;
        }

        for (int day = 0; day < daysToSearch; day++) {

            LocalDate date = startingDate.plusDays(day);

            LocalDateTime candidateStart =
                    date.atTime(windowStart);

            LocalDateTime latestStart =
                    date.atTime(windowEnd).minusMinutes(duration);

            while (!candidateStart.isAfter(latestStart)) {

                LocalDateTime candidateEnd =
                        candidateStart.plusMinutes(duration);

                // Do not schedule activities in the past.
                if (!candidateStart.isBefore(LocalDateTime.now())) {

                    Tasks proposedEvent = new Tasks(
                        task.getSubmitTitle(),
                        task.getTitle(),
                        task.getLocation(),
                        task.getId(),
                        candidateStart,
                        candidateEnd
                    );

                    if (!eventManager.hasConflict(proposedEvent)) {

                        task.setStartTime(candidateStart);
                        task.setEndTime(candidateEnd);

                        return eventManager.addEvent(task);
                    }
                }

                candidateStart = candidateStart.plusMinutes(
                        SEARCH_INTERVAL_MINUTES);
            }
        }

        return false;
    }

    // Determine how long a task takes.
    private int getDuration(Tasks task) {

        if (task.getDurationMinutes() > 0) {
            return task.getDurationMinutes();
        }

        if (task.getStartTime() != null &&
            task.getEndTime() != null) {

            return (int) Duration.between(
                    task.getStartTime(),
                    task.getEndTime()
            ).toMinutes();
        }

        return 0;
    }

    // Schedule a group of tasks, highest priority first.
    public List<Tasks> scheduleTasks(List<Tasks> tasks,
                                     LocalDate startingDate,
                                     int daysToSearch) {

        List<Tasks> orderedTasks = new ArrayList<>(tasks);

        orderedTasks.sort(
            Comparator.comparingInt(Tasks::getPriority)
                      .reversed()
        );

        List<Tasks> failedTasks = new ArrayList<>();

        for (Tasks task : orderedTasks) {

            if (!scheduleTask(task, startingDate, daysToSearch)) {
                failedTasks.add(task);
            }
        }

        return failedTasks;
    }
}
