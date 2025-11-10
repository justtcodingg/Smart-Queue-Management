package com.smartqueue;

public class Time {
    private int hours;
    private int minutes;

    public Time(int hours, int minutes) {
        this.hours = hours;
        this.minutes = minutes;
    }

    public int toMinutes() {
        return hours * 60 + minutes;
    }

    public String toString() {
        return hours + "h " + minutes + "m";
    }

    public static Time fromMinutes(int totalMinutes) {
        return new Time(totalMinutes / 60, totalMinutes % 60);
    }
}
