package com.rajveer.week1.TaskTracker;

public class Task{
    int id;
    String title;
    TaskStatus status;
    int priority;

    Task(int id,String title,int priority){
        if(id <= 0 && (title == null || title.isBlank())){
            throw new IllegalArgumentException("Wrong Arguments.Please check entered Data and Try Again");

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
        this.status = status;
    }

    // toString()

    @Override
    public String toString() {
        return "Task { id: "+id+" title: "+title+" status: "+status+" priority: "+priority+" }";
    }
}
