package org.example.drivingschool.models;

public class Student {
    private String name;
    private String courseId;
    private String instructorName;
    private int hoursDone;
    private int id;
    private boolean firstPayment;
    private boolean secondPayment;
    private String comment;
    private String phone;
    private boolean examReady;

    public Student(String name, String courseId, String instructorName, int hoursDone, int id, boolean firstPayment, boolean secondPayment, String comment, String phone, boolean examReady) {
        this.name = name;
        this.courseId = courseId;
        this.instructorName = instructorName;
        this.hoursDone = hoursDone;
        this.id = id;
        this.firstPayment = firstPayment;
        this.secondPayment = secondPayment;
        this.comment = comment;
        this.phone = phone;
        this.examReady = examReady;
    }

    public boolean isExamReady() {
        return examReady;
    }

    public void setExamReady(boolean examReady) {
        this.examReady = examReady;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public String getInstructorName() {
        return instructorName;
    }

    public void setInstructorName(String instructorName) {
        this.instructorName = instructorName;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCourseId() {
        return courseId;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public int getHoursDone() {
        return hoursDone;
    }

    public void setHoursDone(int hoursDone) {
        this.hoursDone = hoursDone;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public boolean isFirstPayment() {
        return firstPayment;
    }

    public void setFirstPayment(boolean firstPayment) {
        this.firstPayment = firstPayment;
    }

    public boolean isSecondPayment() {
        return secondPayment;
    }

    public void setSecondPayment(boolean secondPayment) {
        this.secondPayment = secondPayment;
    }
}

