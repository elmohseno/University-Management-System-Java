package com.university.model;

public class Classroom {
    private String building;
    private int roomNumber;
    private int capacity;

    public Classroom() {}

    public Classroom(String building, int roomNumber, int capacity) {
        this.building = building;
        this.roomNumber = roomNumber;
        this.capacity = capacity;
    }

    public String getBuilding() { return building; }
    public void setBuilding(String building) { this.building = building; }
    public int getRoomNumber() { return roomNumber; }
    public void setRoomNumber(int roomNumber) { this.roomNumber = roomNumber; }
    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }

    @Override
    public String toString() {
        return "Classroom{" +
                "building='" + building + '\'' +
                ", roomNumber=" + roomNumber +
                ", capacity=" + capacity +
                '}';
    }
} 