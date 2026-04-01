package org.example.comparator;

import org.example.model.University;

public class UniversityProfileComparator implements UniversityComparator {
    @Override
    public int compare(University u1, University u2) {
        return u1.getMainProfile().name().compareTo(u2.getMainProfile().name());
    }
}
