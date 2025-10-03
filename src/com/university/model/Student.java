package com.university.model;

public class Student { // 1
    private int id;
    private String name;
    private String deptName;
    private int totCred;
    private String username;
    private String password;

    public Student() {}
    // 2
    public Student(int id, String name, String deptName, int totCred, String username, String password) {
        this.id = id;
        this.name = name;
        this.deptName = deptName;
        this.totCred = totCred;
        this.username = username;
        this.password = password;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDeptName() { return deptName; }
    public void setDeptName(String deptName) { this.deptName = deptName; }
    public int getTotCred() { return totCred; }
    public void setTotCred(int totCred) { this.totCred = totCred; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    @Override // 3
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", deptName='" + deptName + '\'' +
                ", totCred=" + totCred +
                ", username='" + username + '\'' +
                '}';
    }
} 