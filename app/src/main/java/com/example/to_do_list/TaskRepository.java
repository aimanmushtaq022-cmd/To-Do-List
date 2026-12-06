package com.example.to_do_list;

import java.util.ArrayList;
import java.util.List;

public class TaskRepository {

    private static final List<Task> tasks = new ArrayList<>();
    private static int nextId = 1;

    static {
        add("Finish Mobile App assignment", "Complete Assignment 3 and push to GitHub", false);
        add("Buy groceries", "Milk, eggs, bread and fruits", false);
        add("Read Chapter 5", "Software Engineering - Design Patterns", true);
        add("Gym workout", "30 minutes cardio", false);
        add("Submit lab report", "Database Systems lab 4", true);
        add("Call family", "Weekly call with parents", false);
        add("Prepare presentation", "Group project slides", false);
        add("Pay electricity bill", "Due before 10th", true);
    }

    public static Task add(String title, String description, boolean completed) {
        Task t = new Task(nextId++, title, description, completed);
        tasks.add(t);
        return t;
    }

    public static List<Task> getAll() {
        return new ArrayList<>(tasks);
    }

    public static List<Task> getByStatus(boolean completed) {
        List<Task> result = new ArrayList<>();
        for (Task t : tasks) {
            if (t.isCompleted() == completed) {
                result.add(t);
            }
        }
        return result;
    }

    public static void delete(Task task) {
        tasks.remove(task);
    }

    public static void deleteCompleted() {
        List<Task> toRemove = new ArrayList<>();
        for (Task t : tasks) {
            if (t.isCompleted()) {
                toRemove.add(t);
            }
        }
        tasks.removeAll(toRemove);
    }
}