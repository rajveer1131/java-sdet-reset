package com.rajveer.week1.tasktracker;

public class Task{
    private int id;
    private String title;
    private TaskStatus status;
    private int priority;

    public Task(int id,String title,int priority){
        if(id <= 0){
            throw new IllegalArgumentException("Id must be greater than 0.");
        }
        if(title == null || title.isBlank()){
            throw new IllegalArgumentException("Title can not be null or empty. Try again with a different title");

        }
        this.id = id;
        this.title = title;
        this.status = TaskStatus.TODO;
        this.priority = priority;
    }

    // getId
    public int getId(){
        return id;
    }

    // getTitle

    public String getTitle() {
        return title;
    }

    // getPriority

    public int getPriority() {
        return priority;
    }

    // getStatus

    public TaskStatus getStatus() {
        return status;
    }

    // setStatus()

    public void setStatus(TaskStatus status) {
        if(status == null){
            throw new IllegalArgumentException("Status can not be null.");
        }
        this.status = status;
    }

    // toString()

    @Override
    public String toString() {
        return "Task { id: "+id+" title: "+title+" status: "+status+" priority: "+priority+" }";
    }
}
