package com.example.lab_15;


public class ExamItem {

    private String name;
    private String date;
    private String message;
    private String image1;
    private String image2;

    // Empty constructor (REQUIRED by Firebase)
    public ExamItem() {
    }

    public ExamItem(String name, String date, String message, String image1, String image2) {
        this.name = name;
        this.date = date;
        this.message = message;
        this.image1 = image1;
        this.image2 = image2;
    }

    public String getName() {
        return name;
    }

    public String getDate() {
        return date;
    }

    public String getMessage() {
        return message;
    }

    public String getImage1() {
        return image1;
    }

    public String getImage2() {
        return image2;
    }
}
