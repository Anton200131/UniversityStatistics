package org.example.model;

import org.example.enums.StudyProfile; // Обязательно добавьте этот импорт

public class University {
    private String id;
    private String fullName;
    private String shortName;
    private int yearOfFoundation;
    private StudyProfile mainProfile; // Заменили String на StudyProfile

    public University(String id, String fullName, String shortName, int yearOfFoundation, StudyProfile mainProfile) {
        this.id = id;
        this.fullName = fullName;
        this.shortName = shortName;
        this.yearOfFoundation = yearOfFoundation;
        this.mainProfile = mainProfile;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getShortName() { return shortName; }
    public void setShortName(String shortName) { this.shortName = shortName; }

    public int getYearOfFoundation() { return yearOfFoundation; }
    public void setYearOfFoundation(int yearOfFoundation) { this.yearOfFoundation = yearOfFoundation; }

    public StudyProfile getMainProfile() { return mainProfile; }
    public void setMainProfile(StudyProfile mainProfile) { this.mainProfile = mainProfile; }

    @Override
    public String toString() {
        return String.format("University: %s (%s), ID: %s, Founded: %d, Profile: %s",
                fullName, shortName, id, yearOfFoundation, mainProfile.getProfileName());
    }
}
