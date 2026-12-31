package com.rajveer.week1.tasktracker;

public class TaskApp {

    public static void main(String[] args){
        TaskService service = new TaskService();
        Task task1 = new Task(1,"first",2);
        Task task2 = new Task(2,"Second",1);
        Task task3 = new Task(3,"Third",1);

        service.addTask(task1);
        service.addTask(task2);
        service.addTask(task3);

        service.markDone(task2.getId());

        System.out.println(service.filterByStatus(TaskStatus.DONE));
        System.out.println(service.filterByStatus(TaskStatus.TODO));



    }
}
