package org.example;

import org.example.enums.StudyProfile;
import org.example.io.XlsWriter;
import org.example.model.Statistics;
import org.example.model.Student;
import org.example.model.University;
import org.example.util.StatisticsUtils;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<University> universities = new ArrayList<>();
        universities.add(new University("MGU", "МГУ им. Ломоносова", "МГУ", 1755, StudyProfile.PHYSICS));
        universities.add(new University("MIT", "Massachusetts Institute of Technology", "MIT", 1861, StudyProfile.COMPUTER_SCIENCE));
        universities.add(new University("PHYS", "Московский Физтех", "МФТИ", 1946, StudyProfile.PHYSICS));

        List<Student> students = new ArrayList<>();
        students.add(new Student("Иванов Иван", "MGU", 3, 4.85f));
        students.add(new Student("Петров Петр", "MIT", 1, 4.92f));
        students.add(new Student("Сидоров Сидор", "PHYS", 2, 3.75f));
        students.add(new Student("Алексеев Алексей", "MGU", 4, 4.20f));

        List<Statistics> statisticsList = StatisticsUtils.createStatistics(students, universities);

        String filePath = "statistics.xlsx";
        try {
            XlsWriter.writeStatistics(statisticsList, filePath);
            System.out.println("--- Успех! ---");
            System.out.println("Файл со статистикой создан: " + filePath);
        } catch (IOException e) {
            System.err.println("Ошибка при создании Excel-файла: " + e.getMessage());
        }

        System.out.println("\nСгенерированные данные статистики:");
        statisticsList.forEach(System.out::println);
    }
}
