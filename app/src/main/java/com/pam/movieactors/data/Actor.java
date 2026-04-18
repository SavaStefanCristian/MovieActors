package com.pam.movieactors.data;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "actor_table")
public class Actor {

    @PrimaryKey(autoGenerate = true)
    private int id;

    private String name;
    private String country;
    private String birthday;
    private String shortDescription;
    private String fullDescription;
    private String websiteUrl;
    private String imagePath;

    public Actor(String name, String country, String birthday, String shortDescription, String fullDescription, String websiteUrl, String imagePath) {
        this.name = name;
        this.country = country;
        this.birthday = birthday;
        this.shortDescription = shortDescription;
        this.fullDescription = fullDescription;
        this.websiteUrl = websiteUrl;
        this.imagePath = imagePath;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }

    public String getBirthday() { return birthday; }
    public void setBirthday(String birthday) { this.birthday = birthday; }

    public String getShortDescription() { return shortDescription; }
    public void setShortDescription(String shortDescription) { this.shortDescription = shortDescription; }

    public String getFullDescription() { return fullDescription; }
    public void setFullDescription(String fullDescription) { this.fullDescription = fullDescription; }

    public String getWebsiteUrl() { return websiteUrl; }
    public void setWebsiteUrl(String websiteUrl) { this.websiteUrl = websiteUrl; }

    public String getImagePath() { return imagePath; }
    public void setImagePath(String imagePath) { this.imagePath = imagePath; }
}