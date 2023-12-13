package com.example.shoply.model;

public class Category {
    private String name, icon, color, brife;
    private int id;

    public Category(String name, String icon, String color, String brife, int id) {
        this.name = name;
        this.icon = icon;
        this.color = color;
        this.brife = brife;
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getBrife() {
        return brife;
    }

    public void setBrife(String brife) {
        this.brife = brife;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}
