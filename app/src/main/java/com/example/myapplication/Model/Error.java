package com.example.myapplication.Model;

public class Error {
    public Error(String description, int error) {
        this.description = description;
        this.error = error;
    }

    public Error() {
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getError() {
        return error;
    }

    public void setError(int error) {
        this.error = error;
    }

    private String description;
    private int error;
}
