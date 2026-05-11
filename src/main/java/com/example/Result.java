package com.example;

import java.util.ArrayList;

public class Result {
    private boolean success;
    private ArrayList<Vitamin> data;
    public Result() {
    }
    public Result(boolean success, ArrayList<Vitamin> data) {
        this.success = success;
        this.data = data;
    }
    public boolean isSuccess() {
        return success;
    }
    public void setSuccess(boolean success) {
        this.success = success;
    }
    public ArrayList<Vitamin> getData() {
        return data;
    }
    public void setData(ArrayList<Vitamin> data) {
        this.data = data;
    }
    
}
