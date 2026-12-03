package application;
import java.time.LocalDateTime;
import javax.swing.*;
import java.awt.*;
import java.util.UUID;
import java.time.Duration;
public class Reminder {
	
		
	

	
	
	
	
	
public enum NotificationType {
	PUSH,EMAIL,SMS
}

private final String id;
private final String eventId;
private LocalDateTime triggerTime;
private NotificationType type;
private boolean triggered;
private String message;
public Reminder(String eventId,LocalDateTime triggerTime,NotificationType type,String message) {
	this.id= UUID.randomUUID().toString();
	this.eventId = eventId;
	this.triggerTime = triggerTime;
	this.type = type;
	this.message = message;
	this.triggered = false;
}
public boolean shouldTrigger(LocalDateTime now) {
	return !triggered && ( now.isEqual(triggerTime) || now.isAfter(triggerTime));
}
public void snooze(Duration duration) {
	this.triggerTime = this.triggerTime.plus(duration);
	this.triggered =false;
}
public void dismiss() {
	this.triggered = true;
	
}





}
