package model;

import java.sql.Date;
import java.sql.Timestamp;

public class TaskInfo {
	
	private int taskId;
    private String taskName;
    private String taskContents;
    private Date taskLimitDate;
    private Timestamp taskUpdate;
    private Timestamp taskDelete;
    private String taskUser;
    private int taskStatus;
    private String taskLabel; // taskstatus との結合用
	
    public int getTaskId() {
		return taskId;
	}
	public void setTaskId(int taskId) {
		this.taskId = taskId;
	}
	public String getTaskName() {
		return taskName;
	}
	public void setTaskName(String taskName) {
		this.taskName = taskName;
	}
	public String getTaskContents() {
		return taskContents;
	}
	public void setTaskContents(String taskContents) {
		this.taskContents = taskContents;
	}
	public Date getTaskLimitDate() {
		return taskLimitDate;
	}
	public void setTaskLimitDate(Date taskLimitDate) {
		this.taskLimitDate = taskLimitDate;
	}
	public Timestamp getTaskUpdate() {
		return taskUpdate;
	}
	public void setTaskUpdate(Timestamp taskUpdate) {
		this.taskUpdate = taskUpdate;
	}
	public Timestamp getTaskDelete() {
		return taskDelete;
	}
	public void setTaskDelete(Timestamp taskDelete) {
		this.taskDelete = taskDelete;
	}
	public String getTaskUser() {
		return taskUser;
	}
	public void setTaskUser(String taskUser) {
		this.taskUser = taskUser;
	}
	public int getTaskStatus() {
		return taskStatus;
	}
	public void setTaskStatus(int taskStatus) {
		this.taskStatus = taskStatus;
	}
	public String getTaskLabel() {
		return taskLabel;
	}
	public void setTaskLabel(String taskLabel) {
		this.taskLabel = taskLabel;
	}


}