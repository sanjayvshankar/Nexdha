package com.example.myapplication;

public class UserData {
    private String name, role, company;

    public UserData(String name, String role, String company) {
        this.name = name;
        this.role = role;
        this.company = company;
    }

    public String getName() {
        return name;
    }

    public String getRole() {
        return role;
    }

    public String getCompany() {
        return company;
    }

    @Override
    public String toString() {
        return "UserData{" +
                "name='" + name + '\'' +
                ", role='" + role + '\'' +
                ", company='" + company + '\'' +
                '}';

    }
}
