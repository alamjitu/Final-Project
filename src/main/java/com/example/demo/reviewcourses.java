package com.example.demo;

public class reviewcourses {
    private String mastersCourse;
    private String bachelorscourses;

    public reviewcourses(String mastersCourse, String bachelorscourses) {
        this.mastersCourse = mastersCourse;
        this.bachelorscourses = bachelorscourses;
    }

    public String getMastersCourse() {
        return mastersCourse;
    }

    public void setMastersCourse(String mastersCourse) {
        this.mastersCourse = mastersCourse;
    }

    public String getBachelorscourses() {
        return bachelorscourses;
    }

    public void setBachelorscourses(String bachelorscourses) {
        this.bachelorscourses = bachelorscourses;
    }

    @Override
    public String toString() {
        return "reviewcourses{" +
                "mastersCourse='" + mastersCourse + '\'' +
                ", bachelorscourses='" + bachelorscourses + '\'' +
                '}';
    }
}
