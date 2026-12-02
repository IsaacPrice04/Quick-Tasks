package application;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.Date;
public class EventManager {
private final Map<String, Tasks> events;
public EventManager() {
	this.events = new HashMap<>();
	
}
public boolean addEvent(Tasks event) {
	if(!isValid(event) || hasConflict(event)) {
		return false;
	}
	events.put(event.getId(),event);
	return true;
}
public boolean hasConflict(Tasks newEvent) {
	for(Tasks existing : events.values()) {
		if(newEvent.getStartTime().isBefore(existing.getEndTime())&&
			newEvent.getEndTime().isAfter(existing.getStartTime())){
				return true;
			}
	}
	return false;
	
}
private boolean isValid(Tasks event) {
	return event !=null &&
			event.getStartTime() !=null &&
			event.getEndTime() !=null &&
			event.getEndTime().isAfter(event.getStartTime());
}
public List<Tasks> getEventsForDate(LocalDateTime date){
	return events.values().stream()
			.filter(e -> e.getStartTime().toLocalDate().equals(date))
			.collect(Collectors.toList());
}
public boolean removeEvent ( String eventId) {
	return events.remove(eventId)!=null;
}
	
}
