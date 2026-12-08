package org.example.drivingschool.models;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class Instructor {

    @NotBlank @Size(max = 50)
    private String instructorName;
    @Size(max = 150)
    private String comment;
    @NotBlank @Size(max = 20)
    private String carNr;

    public Instructor(String instructorName, String comment, String carNr) {
        this.instructorName = instructorName;
        this.comment = comment;
        this.carNr = carNr;
    }

    public String getInstructorName() {
        return instructorName;
    }

    public void setInstructorName(String instructorName) {
        this.instructorName = instructorName;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public String getCarNr() {
        return carNr;
    }

    public void setCarNr(String carNr) {
        this.carNr = carNr;
    }
}
