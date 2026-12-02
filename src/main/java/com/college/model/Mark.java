package com.college.model;

public class Mark {
    private String name, subject;
    private int score;
    public Mark(String name, String subject, int score) {
        this.name = name; this.subject = subject; this.score = score;
    }
    public String getName() { return name; }
    public String getSubject() { return subject; }
    public int getScore() { return score; }
    public String getResult() { return score >= 40 ? "Pass" : "Fail"; }
}
