package com.example.taskmanagerapp;

public class Task {
    public String id;
    public String title;
    public String description;

    public Task() {
        // Required for Firebase
    }

    public Task(String id, String title, String description) {
        this.id = id;
        this.title = title;
        this.description = description;
    }
}
