package com.airtribe.learntrack.repository;

import com.airtribe.learntrack.entity.Enrollment;

import java.util.ArrayList;

public class EnrollmentRepository {
    private final ArrayList<Enrollment> enrollments;

    public EnrollmentRepository(){
        this.enrollments = new ArrayList<>();
    }

    public void saveEnrollment(Enrollment enrollment){
        enrollments.add(enrollment);
    }

    public Enrollment findEnrollmentById (int id) {
        for (Enrollment enrollment : enrollments) {
            if (enrollment.getId() == id) {
                return enrollment;
            }
        }

        return null;
    }

    public ArrayList<Enrollment> findEnrollmentsByStudentId (int studentId) {
        ArrayList<Enrollment> resultList = new ArrayList<>();
        for (Enrollment enrollment : enrollments){
            if (enrollment.getStudentId() == studentId){
                resultList.add(enrollment);
            }
        }

        return resultList;
    }

    public ArrayList<Enrollment> findAllEnrollments(){
        return new ArrayList<>(enrollments);
    }
}
