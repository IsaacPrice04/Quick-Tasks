package application;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.Date;
public class EventManager {
	
	
private final Map<String, Tasks> events;
private final String FILE_NAME = "events.dat";

public EventManager() {
	this.events = new HashMap<>();
	loadEvents();
	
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
public List<Tasks> getEventsForDate(LocalDate selectedDate){
	return events.values().stream()
			.filter(e -> e.getStartTime().toLocalDate().equals(selectedDate))
			.collect(Collectors.toList());
}
public boolean removeEvent ( String eventId) {
	return events.remove(eventId)!=null;
}
	public boolean updateEvent(Tasks updateEvent) {
		if(!isValid(updateEvent)) {
			return false;
		}
		Tasks original = events.remove(updateEvent.getId());
		
		if ( original == null) {
			return false;
		}
		if (hasConflict(updateEvent)) {
			events.put(original.getId(), updateEvent);
			return false;
		}
		events.put(updateEvent.getId(),updateEvent); 
		saveEvents();
		return true;
	}
	public void saveEvents() {
		try(ObjectOutputStream output = 
				 new ObjectOutputStream(
						 new FileOutputStream(FILE_NAME))){
			output.writeObject(events);
			System.out.println("Events loaded successfully.");
			
		}catch(IOException e) {
			System.out.println("Error saving events: "+ e.getMessage());
		}
	}
	@SuppressWarnings("unchecked")
	public void loadEvents() {
		File file = new File(FILE_NAME);
		if(!file.exists()) {
			return;
		}
		
		try (ObjectInputStream input =
				 new ObjectInputStream(
						 new FileInputStream(file))){
			Map<String, Tasks>loaded = (Map<String, Tasks>) input.readObject();
			events.putAll(loaded);
			System.out.println("Events loaded successfully.");
		}catch(IOException | ClassNotFoundException e) {
			System.out.println("Error loading events: "+ e.getMessage());
		}
		
	}
	
}
