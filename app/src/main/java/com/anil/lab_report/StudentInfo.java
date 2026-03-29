package com.anil.lab_report;

public class StudentInfo {
    private int id;
    private String name;
    private int marks;

    public StudentInfo(int id, String name, int marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getMarks() { return marks; }
}