package com.example;

public class Vitamin {
    private int id;
    private String name;
    private String form;
    private double price;

    public Vitamin() {}

    public Vitamin(int id, String name, String form, double price) {
        this.id = id;
        this.name = name;
        this.form = form;
        this.price = price;
    }

    public Vitamin(String name, String form, double price) {
        this.name = name;
        this.form = form;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getForm() {
        return form;
    }

    public void setForm(String form) {
        this.form = form;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    
    
}
