package com.university.model;

public class Instructor {
    private int id;
    private String name;
    private String deptName;
    private double salary;
    private String username;
    private String password;

    public Instructor() {}

    public Instructor(int id, String name, String deptName, double salary, String username, String password) {
        this.id = id;
        this.name = name;
        this.deptName = deptName;
        this.salary = salary;
        this.username = username;
        this.password = password;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDeptName() { return deptName; }
    public void setDeptName(String deptName) { this.deptName = deptName; }
    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    @Override
    public String toString() {
        return "Instructor{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", deptName='" + deptName + '\'' +
                ", salary=" + salary +
                ", username='" + username + '\'' +
                '}';
    }
} 