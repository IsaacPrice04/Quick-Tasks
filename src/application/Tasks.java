package application;
import java.time.LocalDateTime;
public class Tasks {
private String location, title,id;
private LocalDateTime startTime,endTime;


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



}
