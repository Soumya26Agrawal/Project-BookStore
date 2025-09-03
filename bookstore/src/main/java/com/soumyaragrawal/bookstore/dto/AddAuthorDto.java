package com.soumyaragrawal.bookstore.dto;

public class AddAuthorDto {
    private String username;
    private String name;
    private int workCount;

    public AddAuthorDto(){}

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getWorkCount() {
        return workCount;
    }

    public void setWorkCount(int workCount) {
        this.workCount = workCount;
    }
}
