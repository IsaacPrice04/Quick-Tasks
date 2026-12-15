package application;


import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.LocalTime;


public class Tasks implements Serializable{
	
	
private static final long serialVersionUID = 1L;
private String location, title,id,submitTitle;
private LocalDateTime startTime,endTime;
private boolean flexible;
private int durationMinutes;
private LocalTime preferredEndTime;
private int priority;
private LocalTime preferredStartTime;




public Tasks(String submitTitle, String title, String location, String id, LocalDateTime startTime,LocalDateTime endTime) {
	this.title = title;
	this.location = location;
	this.id =id;
	this.startTime = startTime;
	this.endTime=endTime;
	this.submitTitle = submitTitle;
}
public Tasks() {
	
}

public void setTitle(String title) {
	this.title = title;
	
}
public void setStartTime(LocalDateTime startTime) {
	this.startTime = startTime;
}
public void setEndTime(LocalDateTime endTime) {
	this.endTime = endTime;
}
public void setLocation(String location) {
	this.location = location;
}
public void setSubmitTitle(String submitTitle) {
	this.submitTitle= submitTitle;
}

public void setId(String id) {
	this.id = id;
}
public String getId() {
	return id;
}
public LocalDateTime getStartTime() {
	return startTime;
}
public LocalDateTime getEndTime() {
	return endTime;
}

public String getLocation() {
	return location;
}
public String getTitle() {
	return title;
}
public String getSubmitTitle() {
	return submitTitle;
}
 public boolean isFlexible() {
	 return flexible;
 }
 public void setFlexible(boolean flexible) {
	 this.flexible = flexible;
 }
 public int getDurationMinutes() {
	 return durationMinutes;
 }
 public void setDurationMinutes(int durationMinutes) {
	 this.durationMinutes = durationMinutes;
 }
 
 public int getPriority() {
	 return priority;
 }
 public void setPriority(int priority) {
	 if (priority < 1 || priority > 5) {
		 throw new IllegalArgumentException("Priority must be between 1 and 5. ");
		 
	 }
	 this.priority = priority;
 }
 public LocalTime getPreferredStartTime() {
	 return preferredStartTime;
 }
 public void setPreferredStartTime(LocalTime preferredStartTime) {
	 this.preferredStartTime = preferredStartTime;
 }
 public LocalTime getPreferredEndTime() {
	 return preferredEndTime;
 }
 public void setPreferredEndTime(LocalTime preferredEndTime) {
	 this.preferredEndTime = preferredEndTime;
 }

}
