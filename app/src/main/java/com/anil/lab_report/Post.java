package com.anil.lab_report;

import com.google.gson.annotations.SerializedName;

public class Post {
    private Integer id;
    private String name;
    private String email;

    public Post(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }
}
