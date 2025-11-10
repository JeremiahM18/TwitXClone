package com.example.twitxclone.model;

public class User {
    private String email;
    private String dob;
    public static final String N_KEY = "EMAILV";
    public static final String DOB_KEY = "DOBV";

//    public User(String email, String dob) {
//        this.email = email;
//        this.dob = dob;
//    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }

    public String getEmail() {
        return email;
    }

    public String getDob() {
        return dob;
    }
}
