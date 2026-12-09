package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.enums.EnrollmentStatus;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.repository.EnrollmentRepository;
import com.airtribe.learntrack.util.IdGenerator;

import java.time.LocalDate;
import java.util.ArrayList;

public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final StudentService studentService;
    private final CourseService courseService;


    public EnrollmentService(EnrollmentRepository enrollmentRepository, StudentService studentService, CourseService courseService) {
        this.enrollmentRepository = enrollmentRepository;
        this.studentService = studentService;
        this.courseService = courseService;
    }

    public Enrollment enrollStudent(int studentId, int courseId) {
        studentService.findStudentById(studentId);
        courseService.findCourseById(courseId);
        Student student = studentService.findStudentById(studentId);
        if (!student.isActive()) {
            throw new InvalidInputException("An inactive student cannot enroll in a course.");
        }

        Course course = courseService.findCourseById(courseId);
        if (!course.isActive()) {
            throw new InvalidInputException("A student cannot enroll in an inactive course.");
        }
        int enrollmentId = IdGenerator.getNextEnrollmentId();
        LocalDate enrollmentDate = LocalDate.now();
        EnrollmentStatus status = EnrollmentStatus.ACTIVE;
        Enrollment enrollment = new Enrollment(enrollmentId, studentId, courseId, enrollmentDate, status);
        enrollmentRepository.saveEnrollment(enrollment);
        return enrollment;
    }

    public ArrayList<Enrollment> listEnrollmentsForStudent(int studentId) {
        studentService.findStudentById(studentId);
        return enrollmentRepository.findEnrollmentsByStudentId(studentId);
    }

    public void changeEnrollmentStatus(int enrollmentId, EnrollmentStatus status) {
        Enrollment enrollment = enrollmentRepository.findEnrollmentById(enrollmentId);
        if (enrollment == null) {
            throw new EntityNotFoundException("The Enrollment with ID" + " " + enrollmentId + " " + "was not found");
        }
        enrollment.setStatus(status);
    }

}
