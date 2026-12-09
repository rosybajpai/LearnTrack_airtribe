package com.airtribe.learntrack.repository;

import com.airtribe.learntrack.entity.Student;

import java.util.ArrayList;

public class StudentRepository {
    private final ArrayList<Student> students;

    public StudentRepository() {
        this.students = new ArrayList<>();
    }

    public void saveStudent(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("Student cannot be null.");
        }
        students.add(student);
    }

    public Student findStudentById(int id) {
        for (Student student: students){
            if(student.getId() == id){
                return student;
            }
        }
        return null;
    }

    public ArrayList<Student> findAllStudents() {
        return new ArrayList<>(students);
    }
}
