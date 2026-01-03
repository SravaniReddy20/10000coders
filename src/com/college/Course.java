package com.college;
public class Course {

    private String courseCode;
    private String courseTitle;
    private double courseFee;

    public Course(String courseCode, String courseTitle, double courseFee) {
        this.courseCode = courseCode;
        this.courseTitle = courseTitle;
        this.courseFee = courseFee;
    }

    public double getCourseFee() {
        return courseFee;
    }

    public void setCourseFee(double courseFee) {
        this.courseFee = courseFee;
    }
}
