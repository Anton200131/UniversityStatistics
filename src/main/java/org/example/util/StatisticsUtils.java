package org.example.util;

import org.example.enums.StudyProfile;
import org.example.model.Statistics;
import org.example.model.Student;
import org.example.model.University;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

public class StatisticsUtils {

    private StatisticsUtils() {}

    public static List<Statistics> createStatistics(List<Student> students, List<University> universities) {
        List<Statistics> statisticsList = new ArrayList<>();

        Set<StudyProfile> profiles = universities.stream()
                .map(University::getMainProfile)
                .collect(Collectors.toSet());

        profiles.forEach(profile -> {
            List<University> profileUniversities = universities.stream()
                    .filter(u -> u.getMainProfile().equals(profile))
                    .collect(Collectors.toList());

            List<String> universityIds = profileUniversities.stream()
                    .map(University::getId)
                    .collect(Collectors.toList());

            List<Student> profileStudents = students.stream()
                    .filter(s -> universityIds.contains(s.getUniversityId()))
                    .collect(Collectors.toList());

            int numberOfUniversities = profileUniversities.size();
            int numberOfStudents = profileStudents.size();

            String universityNames = profileUniversities.stream()
                    .map(University::getFullName)
                    .collect(Collectors.joining(", "));

            double avgScore = 0;
            if (numberOfStudents > 0) {
                double totalScore = profileStudents.stream()
                        .mapToDouble(Student::getAvgExamScore)
                        .sum();
                avgScore = BigDecimal.valueOf(totalScore / numberOfStudents)
                        .setScale(2, RoundingMode.HALF_UP)
                        .doubleValue();
            }

            statisticsList.add(new Statistics(
                    profile,
                    avgScore,
                    numberOfStudents,
                    numberOfUniversities,
                    universityNames
            ));
        });

        return statisticsList;
    }
}
