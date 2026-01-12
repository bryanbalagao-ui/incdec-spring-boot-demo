package com.example.demo.checkstudytask3;

public class CheckStudy {
    /*
    Enhance code student.getTeacherName() == "Lee" It compares object references, not string values. should be "Lee".equals(student.getTeacherName())
    checkStudy does not clearly describe what is being checked. need a descriptive name (example isEligibleForDistinction).
    Multiple nested if statements make the logic hard to read make it understandable.
    "Lee" is hard-coded. It would be better as a constant or configuration value.
    The method assumes student and student.getTeacherName() are never null. This could cause runtime errors if assumptions change.
    */

    // Here is a sample code for optimizing the code for checkStudy.
   /*
   private static final String REQUIRED_TEACHER = "Lee";

    boolean isEligibleForDistinction(Student student) {
        if (student == null) {
            return false;
        }

        return student.isLoggedIn()
                && REQUIRED_TEACHER.equals(student.getTeacherName())
                && student.isEnrolledInMaths()
                && student.hasDistinction();
    }
    */

}
