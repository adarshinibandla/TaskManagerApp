package com.example.taskmanagerapp;

public class TaskModel {
    private String title, description, key;

    public TaskModel() {} // Needed for Firebase

    public TaskModel(String title, String description){
        this.title = title;
        this.description = description;
    }

    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getKey() { return key; }

    public void setTitle(String title) { this.title = title; }
    public void setDescription(String description) { this.description = description; }
    public void setKey(String key) { this.key = key; }
}
