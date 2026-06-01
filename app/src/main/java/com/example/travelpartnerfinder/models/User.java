package com.example.travelpartnerfinder.models;

import java.io.Serializable;
import java.util.List;

public class User implements Serializable {
    private String userId;
    private String name;
    private int age;
    private String bio;
    private String travelStyle;
    private String profilePhotoUrl;
    private List<String> languagesSpoken;

    public User() {
        // Default constructor required for calls to DataSnapshot.getValue(User.class)
    }

    public User(String userId, String name, int age, String bio, String travelStyle, String profilePhotoUrl, List<String> languagesSpoken) {
        this.userId = userId;
        this.name = name;
        this.age = age;
        this.bio = bio;
        this.travelStyle = travelStyle;
        this.profilePhotoUrl = profilePhotoUrl;
        this.languagesSpoken = languagesSpoken;
    }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio; }

    public String getTravelStyle() { return travelStyle; }
    public void setTravelStyle(String travelStyle) { this.travelStyle = travelStyle; }

    public String getProfilePhotoUrl() { return profilePhotoUrl; }
    public void setProfilePhotoUrl(String profilePhotoUrl) { this.profilePhotoUrl = profilePhotoUrl; }

    public List<String> getLanguagesSpoken() { return languagesSpoken; }
    public void setLanguagesSpoken(List<String> languagesSpoken) { this.languagesSpoken = languagesSpoken; }
}
