package com.example.demo;

import java.time.LocalDate;

public class viewPerformance {
    private String department;
    private LocalDate timePeriod;

    public viewPerformance(String department, LocalDate timePeriod) {
        this.department = department;
        this.timePeriod = timePeriod;

    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public LocalDate getTimePeriod() {
        return timePeriod;
    }

    public void setTimePeriod(LocalDate timePeriod) {
        this.timePeriod = timePeriod;
    }

    @Override
    public String toString() {
        return "viewPerformance{" +
                "department='" + department + '\'' +
                ", timePeriod=" + timePeriod +
                '}';
    }
}
