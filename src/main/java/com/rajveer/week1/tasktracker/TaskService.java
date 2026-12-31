package com.rajveer.week1.tasktracker;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TaskService {
    private final Map<Integer,Task> tasks = new HashMap<>();

    // addTask(Task task)
    public void addTask(Task task){
        if(task == null){
            throw new IllegalArgumentException("Task can not be null");
        }
        if (tasks.containsKey(task.getId())){
            throw new IllegalArgumentException("Task Id can not be a duplicate.");
        }
        tasks.put(task.getId(),task);
    }

    // findById(int id)
    public Task findById(int id){
        if (!tasks.containsKey(id)){
            throw new TaskNotFoundException("Task with this id does not exist.");
        }
        return tasks.get(id);
    }


    // markDone(int id)
    public void markDone(int id){
        Task task = findById(id);
        task.setStatus(TaskStatus.DONE);
        tasks.put(id,task);
    }

    // filterByStatus(TaskStatus status)
    public List<Task> filterByStatus(TaskStatus status){
        List<Task> result = new ArrayList<>();
        if(status == null){
            throw new IllegalArgumentException("Status can not be null");
        }
        for(int i: tasks.keySet()){
            if(tasks.get(i).getStatus()==status){
                result.add(tasks.get(i));
            }
        }
        return result;
    }
}
