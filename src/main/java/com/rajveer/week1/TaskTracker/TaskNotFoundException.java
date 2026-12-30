package com.rajveer.week1.TaskTracker;

public class TaskNotFoundException extends RuntimeException{
    TaskNotFoundException(String message){
        super(message);
    }
}
