package com.example.myapplication;

import androidx.annotation.NonNull;

public class ProductsData {
    private String  title;
    private int id;

    public ProductsData(int id, String title) {
        this.id = id;
        this.title = title;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    @Override
    public String toString() {
        return "ProductsData{" +
                "title='" + title + '\'' +
                ", id=" + id +
                '}';
    }
}
