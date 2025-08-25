package com.view.whatsapp;

public class User {
    private String uid;
    private String name;
    private String email;
    private String profileImage;

    public User() {} // Needed for Firebase

    public User(String uid, String name, String email, String profileImage) {
        this.uid = uid;
        this.name = name;
        this.email = email;
        this.profileImage = profileImage;
    }

    public String getUid() { return uid; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getProfileImage() { return profileImage; }
}

