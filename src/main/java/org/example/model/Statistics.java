package org.example.model;

import org.example.enums.StudyProfile;

public class Statistics {


    private StudyProfile profile;
    private double avgExamScore;
    private int numberOfStudents;
    private int numberOfUniversities;
    private String universityNames;

    public Statistics(StudyProfile profile, double avgExamScore, int numberOfStudents,
                      int numberOfUniversities, String universityNames) {
        this.profile = profile;
        this.avgExamScore = avgExamScore;
        this.numberOfStudents = numberOfStudents;
        this.numberOfUniversities = numberOfUniversities;
        this.universityNames = universityNames;
    }

    public StudyProfile getProfile() { return profile; }
    public void setProfile(StudyProfile profile) { this.profile = profile; }

    public double getAvgExamScore() { return avgExamScore; }
    public void setAvgExamScore(double avgExamScore) { this.avgExamScore = avgExamScore; }

    public int getNumberOfStudents() { return numberOfStudents; }
    public void setNumberOfStudents(int numberOfStudents) { this.numberOfStudents = numberOfStudents; }

    public int getNumberOfUniversities() { return numberOfUniversities; }
    public void setNumberOfUniversities(int numberOfUniversities) { this.numberOfUniversities = numberOfUniversities; }

    public String getUniversityNames() { return universityNames; }
    public void setUniversityNames(String universityNames) { this.universityNames = universityNames; }

    @Override
    public String toString() {
        return "Statistics{" +
                "profile=" + profile +
                ", avgExamScore=" + avgExamScore +
                ", numberOfStudents=" + numberOfStudents +
                ", numberOfUniversities=" + numberOfUniversities +
                ", universityNames='" + universityNames + '\'' +
                '}';
    }
}
