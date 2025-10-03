package com.university.model;

public class Advisor {
    private int sId;
    private Integer iId;

    public Advisor() {}

    public Advisor(int sId, Integer iId) {
        this.sId = sId;
        this.iId = iId;
    }

    public int getsId() { return sId; }
    public void setsId(int sId) { this.sId = sId; }
    public Integer getiId() { return iId; }
    public void setiId(Integer iId) { this.iId = iId; }

    @Override
    public String toString() {
        return "Advisor{" +
                "sId=" + sId +
                ", iId=" + iId +
                '}';
    }
} 