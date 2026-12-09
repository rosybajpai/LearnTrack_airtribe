package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.repository.StudentRepository;
import com.airtribe.learntrack.util.IdGenerator;

import java.util.ArrayList;

public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student addStudent(String firstName, String lastName, String email, String batch){

        int studentId = IdGenerator.getNextStudentId();
        Student student = new Student(studentId,firstName, lastName, email, batch);
        studentRepository.saveStudent(student);
       return student;

    }

    public ArrayList<Student> listStudents(){
        return studentRepository.findAllStudents();

    }

    public Student findStudentById(int studentId){
        Student student = studentRepository.findStudentById(studentId);
        if (student == null){
            throw new EntityNotFoundException("Student with ID" + " " +studentId + " " +"was not found");
        }

        return student;
    }

    public void deactivateStudent(int deactivateId){

        Student student = findStudentById(deactivateId);
        student.setActive(false);
    }

    public Student updateStudent(int studentId, String newFirstName, String newLastName, String newEmail, String newBatch){
        Student updatedStudent = findStudentById(studentId);
        updatedStudent.setFirstName(newFirstName);
        updatedStudent.setLastName(newLastName);
        updatedStudent.setEmail(newEmail);
        updatedStudent.setBatch(newBatch);

        return updatedStudent;
    }


}
