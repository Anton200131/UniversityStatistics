package org.example.comparator;

import org.example.enums.StudentComparatorType;
import org.example.enums.UniversityComparatorType;

public class ComparatorUtils {

    private ComparatorUtils() {}

    public static StudentComparator getStudentComparator(StudentComparatorType type) {
        switch (type) {
            case FULL_NAME:
                return new StudentFullNameComparator();
            case AVG_SCORE:
                return new StudentAvgScoreComparator();
            case COURSE_NUMBER:
                return new StudentCourseNumberComparator();
            case UNIVERSITY_ID:
                return new StudentUniversityIdComparator();
            default:
                return new StudentFullNameComparator();
        }
    }

    public static UniversityComparator getUniversityComparator(UniversityComparatorType type) {
        switch (type) {
            case ID:
                return new UniversityIdComparator();
            case FULL_NAME:
                return new UniversityFullNameComparator();
            case SHORT_NAME:
                return new UniversityShortNameComparator();
            case PROFILE:
                return new UniversityProfileComparator();
            case YEAR:
                return new UniversityYearComparator();
            default:
                return new UniversityFullNameComparator();
        }
    }
}
