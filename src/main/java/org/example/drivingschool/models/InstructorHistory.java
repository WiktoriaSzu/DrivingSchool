package org.example.drivingschool.models;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class InstructorHistory {
    private int history_id;
    @Positive
    private int studentId;
    @Size(max = 50)
    private String instructorName;
    @Min(1) @Max(500)
    private int hours;
    


    public InstructorHistory(int history_id, int studentId, String instructorName, int hours) {
        this.history_id = history_id;
        this.studentId = studentId;
        this.instructorName = instructorName;
        this.hours = hours;
    }

    public int getHistoryId() {
        return history_id;
    }

    public void setHistoryId(int history_id) {
        this.history_id = history_id;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getInstructorName() {
        return instructorName;
    }

    public void setInstructorName(String instructorName) {
        this.instructorName = instructorName;
    }

    public int getHours() {
        return hours;
    }

    public void setHours(int hours) {
        this.hours = hours;
    }

}
