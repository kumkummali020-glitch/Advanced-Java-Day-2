package com.feedback.model;

public class Feedback {
    private final String student;
    private final String course;
    private final int rating;
    private final String comments;

    public Feedback(String student, String course, int rating, String comments) {
        this.student = student;
        this.course = course;
        this.rating = rating;
        this.comments = comments;
    }

    public String getStudent() { return student; }
    public String getCourse() { return course; }
    public int getRating() { return rating; }
    public String getComments() { return comments; }
}