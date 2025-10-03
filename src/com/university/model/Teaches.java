package com.university.model;

public class Teaches {
    private int id;
    private String courseId;
    private int secId;
    private String semester;
    private int year;

    public Teaches() {}

    public Teaches(int id, String courseId, int secId, String semester, int year) {
        this.id = id;
        this.courseId = courseId;
        this.secId = secId;
        this.semester = semester;
        this.year = year;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getCourseId() { return courseId; }
    public void setCourseId(String courseId) { this.courseId = courseId; }
    public int getSecId() { return secId; }
    public void setSecId(int secId) { this.secId = secId; }
    public String getSemester() { return semester; }
    public void setSemester(String semester) { this.semester = semester; }
    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }

    @Override
    public String toString() {
        return "Teaches{" +
                "id=" + id +
                ", courseId='" + courseId + '\'' +
                ", secId=" + secId +
                ", semester='" + semester + '\'' +
                ", year=" + year +
                '}';
    }
} 