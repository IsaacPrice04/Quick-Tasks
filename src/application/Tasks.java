package application;


import java.io.Serializable;
import java.time.LocalDateTime;


public class Tasks implements Serializable{
	
	
private static final long serialVersionUID = 1L;
private String location, title,id,submitTitle;
private LocalDateTime startTime,endTime;







public Tasks(String submitTitle, String title, String location, String id, LocalDateTime startTime,LocalDateTime endTime) {
	this.title = title;
	this.location = location;
	this.id =id;
	this.startTime = startTime;
	this.endTime=endTime;
	this.submitTitle = submitTitle;
}
public Tasks() {
	this.title = title;
	this.location = location;
	this.id =id;
	this.startTime = startTime;
	this.endTime=endTime;
	
	this.submitTitle = submitTitle;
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


}
