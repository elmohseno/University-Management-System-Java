package com.university.model;

public class Prereq {
    private String courseId;
    private String prereqId;

    public Prereq() {}

    public Prereq(String courseId, String prereqId) {
        this.courseId = courseId;
        this.prereqId = prereqId;
    }

    public String getCourseId() { return courseId; }
    public void setCourseId(String courseId) { this.courseId = courseId; }
    public String getPrereqId() { return prereqId; }
    public void setPrereqId(String prereqId) { this.prereqId = prereqId; }

    @Override
    public String toString() {
        return "Prereq{" +
                "courseId='" + courseId + '\'' +
                ", prereqId='" + prereqId + '\'' +
                '}';
    }
} 