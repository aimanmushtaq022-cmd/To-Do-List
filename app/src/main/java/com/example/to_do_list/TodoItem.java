package com.example.to_do_list;

import com.google.gson.annotations.SerializedName;

public class TodoItem {

    private int userId;
    private int id;

    @SerializedName("todo")
    private String title;

    private boolean completed;

    public int getUserId() {
        return userId;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public boolean isCompleted() {
        return completed;
    }
}