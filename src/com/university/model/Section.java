package com.university.model;

public class Section {
    private String courseId;
    private int secId;
    private String semester;
    private int year;
    private String building;
    private int roomNumber;
    private String timeSlotId;

    public Section() {}

    public Section(String courseId, int secId, String semester, int year, String building, int roomNumber, String timeSlotId) {
        this.courseId = courseId;
        this.secId = secId;
        this.semester = semester;
        this.year = year;
        this.building = building;
        this.roomNumber = roomNumber;
        this.timeSlotId = timeSlotId;
    }

    public String getCourseId() { return courseId; }
    public void setCourseId(String courseId) { this.courseId = courseId; }
    public int getSecId() { return secId; }
    public void setSecId(int secId) { this.secId = secId; }
    public String getSemester() { return semester; }
    public void setSemester(String semester) { this.semester = semester; }
    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }
    public String getBuilding() { return building; }
    public void setBuilding(String building) { this.building = building; }
    public int getRoomNumber() { return roomNumber; }
    public void setRoomNumber(int roomNumber) { this.roomNumber = roomNumber; }
    public String getTimeSlotId() { return timeSlotId; }
    public void setTimeSlotId(String timeSlotId) { this.timeSlotId = timeSlotId; }

    @Override
    public String toString() {
        return "Section{" +
                "courseId='" + courseId + '\'' +
                ", secId=" + secId +
                ", semester='" + semester + '\'' +
                ", year=" + year +
                ", building='" + building + '\'' +
                ", roomNumber=" + roomNumber +
                ", timeSlotId='" + timeSlotId + '\'' +
                '}';
    }
} 