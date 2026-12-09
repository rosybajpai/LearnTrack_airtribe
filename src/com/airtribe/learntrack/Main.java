package com.airtribe.learntrack;

import java.util.ArrayList;
import java.util.Scanner;

import com.airtribe.learntrack.constants.AppConstants;
import com.airtribe.learntrack.constants.MenuOptions;
import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.enums.CourseStatus;
import com.airtribe.learntrack.enums.EnrollmentStatus;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.repository.CourseRepository;
import com.airtribe.learntrack.repository.EnrollmentRepository;
import com.airtribe.learntrack.repository.StudentRepository;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;
import com.airtribe.learntrack.util.InputValidator;

public class Main {

    public static void main(String[] args) {
        StudentRepository studentRepository = new StudentRepository();
        CourseRepository courseRepository = new CourseRepository();
        EnrollmentRepository enrollmentRepository = new EnrollmentRepository();

        StudentService studentService = new StudentService(studentRepository);
        CourseService courseService = new CourseService(courseRepository);
        EnrollmentService enrollmentService =
                new EnrollmentService(enrollmentRepository, studentService, courseService);

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println(AppConstants.APP_TITLE);
            System.out.println(MenuOptions.STUDENT_MANAGEMENT + ". Student Management");
            System.out.println(MenuOptions.COURSE_MANAGEMENT + ". Course Management");
            System.out.println(MenuOptions.ENROLLMENT_MANAGEMENT + ". Enrollment Management");
            System.out.println(MenuOptions.EXIT + ". Exit");

            String choiceText = scanner.nextLine();
            try {
                int choice = InputValidator.parseInt(choiceText, "Main menu choice");
                switch (choice) {
                    case MenuOptions.STUDENT_MANAGEMENT:
                        studentMenu(scanner, studentService);
                        break;
                    case MenuOptions.COURSE_MANAGEMENT:
                        courseMenu(scanner, courseService);
                        break;
                    case MenuOptions.ENROLLMENT_MANAGEMENT:
                        enrollmentMenu(scanner, enrollmentService);
                        break;
                    case MenuOptions.EXIT:
                        System.out.println(AppConstants.EXIT_MESSAGE);
                        running = false;
                        break;
                    default:
                        System.out.println("Please choose an option from 1 to 4.");
                }
            } catch (InvalidInputException exception) {
                System.out.println(exception.getMessage());
            }
        }

        scanner.close();
    }

    private static void studentMenu(Scanner scanner, StudentService studentService) {
        boolean studentMenuRunning = true;

        while (studentMenuRunning) {
            System.out.println(MenuOptions.ADD_STUDENT + ". Add Student");
            System.out.println(MenuOptions.LIST_STUDENTS + ". List Students");
            System.out.println(MenuOptions.FIND_STUDENT_BY_ID + ". Find Student by ID");
            System.out.println(MenuOptions.DEACTIVATE_STUDENT + ". Deactivate Student");
            System.out.println(MenuOptions.BACK_TO_MAIN + ". Back to Main Menu");

            String choiceText = scanner.nextLine();
            try {
                int choice = InputValidator.parseInt(choiceText, "Student menu choice");
                switch (choice) {
                    case MenuOptions.ADD_STUDENT: {
                        System.out.println("Enter first name:");
                        String firstName = scanner.nextLine();
                        System.out.println("Enter last name:");
                        String lastName = scanner.nextLine();
                        System.out.println("Enter email:");
                        String email = scanner.nextLine();
                        System.out.println("Enter batch:");
                        String batch = scanner.nextLine();

                        Student newStudent =
                                studentService.addStudent(firstName, lastName, email, batch);
                        System.out.println("Student added successfully. ID: " + newStudent.getId()
                                + " | Name: " + newStudent.getDisplayName());
                        break;
                    }

                    case MenuOptions.LIST_STUDENTS: {
                        ArrayList<Student> students = studentService.listStudents();
                        if (students.isEmpty()) {
                            System.out.println("No students have been added yet.");
                        } else {
                            for (Student student : students) {
                                System.out.println("ID: " + student.getId()
                                        + " | Name: " + student.getDisplayName()
                                        + " | Email: " + student.getEmail()
                                        + " | Active: " + student.isActive());
                            }
                        }
                        break;
                    }

                    case MenuOptions.FIND_STUDENT_BY_ID: {
                        System.out.println("Enter the student ID to find:");
                        String idText = scanner.nextLine();
                        int studentId = InputValidator.parseInt(idText, "Student ID");

                        try {
                            Student student = studentService.findStudentById(studentId);
                            printStudent(student);
                        } catch (EntityNotFoundException exception) {
                            System.out.println(exception.getMessage());
                        }
                        break;
                    }

                    case MenuOptions.DEACTIVATE_STUDENT: {
                        System.out.println("Enter the student ID to deactivate:");
                        String idText = scanner.nextLine();
                        int studentId = InputValidator.parseInt(idText, "Student ID");

                        try {
                            studentService.deactivateStudent(studentId);
                            System.out.println("Student with ID " + studentId + " was deactivated.");
                        } catch (EntityNotFoundException exception) {
                            System.out.println(exception.getMessage());
                        }
                        break;
                    }

                    case MenuOptions.BACK_TO_MAIN:
                        studentMenuRunning = false;
                        break;

                    default:
                        System.out.println("Please choose an option from 1 to 5.");
                }
            } catch (InvalidInputException exception) {
                System.out.println(exception.getMessage());
            }
        }
    }

    private static void courseMenu(Scanner scanner, CourseService courseService) {
        boolean courseMenuRunning = true;

        while (courseMenuRunning) {
            System.out.println(MenuOptions.ADD_COURSE + ". Add Course");
            System.out.println(MenuOptions.LIST_COURSES + ". List Courses");
            System.out.println(MenuOptions.ACTIVATE_COURSE + ". Activate Course");
            System.out.println(MenuOptions.DEACTIVATE_COURSE + ". Deactivate Course");
            System.out.println(MenuOptions.BACK_TO_MAIN + ". Back to Main Menu");

            String choiceText = scanner.nextLine();
            try {
                int choice = InputValidator.parseInt(choiceText, "Course menu choice");
                switch (choice) {
                    case MenuOptions.ADD_COURSE: {
                        System.out.println("Enter course name:");
                        String courseName = scanner.nextLine();
                        System.out.println("Enter course description:");
                        String description = scanner.nextLine();
                        System.out.println("Enter course duration in weeks:");
                        String durationText = scanner.nextLine();
                        int durationInWeeks =
                                InputValidator.parseInt(durationText, "Course duration");

                        Course course =
                                courseService.addCourse(courseName, description, durationInWeeks);
                        System.out.println("Course added successfully. ID: " + course.getId()
                                + " | Name: " + course.getCourseName());
                        break;
                    }

                    case MenuOptions.LIST_COURSES: {
                        ArrayList<Course> courses = courseService.listCourses();
                        if (courses.isEmpty()) {
                            System.out.println("No courses have been added yet.");
                        } else {
                            for (Course course : courses) {
                                System.out.println("ID: " + course.getId()
                                        + " | Name: " + course.getCourseName()
                                        + " | Description: " + course.getDescription()
                                        + " | Duration (weeks): " + course.getDurationInWeeks()
                                        + " | Active: " + course.isActive());
                            }
                        }
                        break;
                    }

                    case MenuOptions.ACTIVATE_COURSE: {
                        System.out.println("Enter the course ID to activate:");
                        String idText = scanner.nextLine();
                        int courseId = InputValidator.parseInt(idText, "Course ID");

                        try {
                            courseService.changeCourseStatus(courseId, CourseStatus.ACTIVE);
                            System.out.println("Course with ID " + courseId + " was activated.");
                        } catch (EntityNotFoundException exception) {
                            System.out.println(exception.getMessage());
                        }
                        break;
                    }

                    case MenuOptions.DEACTIVATE_COURSE: {
                        System.out.println("Enter the course ID to deactivate:");
                        String idText = scanner.nextLine();
                        int courseId = InputValidator.parseInt(idText, "Course ID");

                        try {
                            courseService.changeCourseStatus(courseId, CourseStatus.INACTIVE);
                            System.out.println("Course with ID " + courseId + " was deactivated.");
                        } catch (EntityNotFoundException exception) {
                            System.out.println(exception.getMessage());
                        }
                        break;
                    }

                    case MenuOptions.BACK_TO_MAIN:
                        courseMenuRunning = false;
                        break;

                    default:
                        System.out.println("Please choose an option from 1 to 5.");
                }
            } catch (InvalidInputException exception) {
                System.out.println(exception.getMessage());
            }
        }
    }

    private static void enrollmentMenu(Scanner scanner, EnrollmentService enrollmentService) {
        boolean enrollmentMenuRunning = true;

        while (enrollmentMenuRunning) {
            System.out.println(MenuOptions.ENROLL_STUDENT + ". Enroll Student in Course");
            System.out.println(MenuOptions.LIST_STUDENT_ENROLLMENTS
                    + ". List Enrollments for Student");
            System.out.println(MenuOptions.COMPLETE_ENROLLMENT + ". Complete Enrollment");
            System.out.println(MenuOptions.CANCEL_ENROLLMENT + ". Cancel Enrollment");
            System.out.println(MenuOptions.BACK_TO_MAIN + ". Back to Main Menu");

            String choiceText = scanner.nextLine();
            try {
                int choice = InputValidator.parseInt(choiceText, "Enrollment menu choice");
                switch (choice) {
                    case MenuOptions.ENROLL_STUDENT: {
                        System.out.println("Enter student ID:");
                        String studentIdText = scanner.nextLine();
                        int studentId = InputValidator.parseInt(studentIdText, "Student ID");

                        System.out.println("Enter course ID:");
                        String courseIdText = scanner.nextLine();
                        int courseId = InputValidator.parseInt(courseIdText, "Course ID");

                        try {
                            Enrollment enrollment =
                                    enrollmentService.enrollStudent(studentId, courseId);
                            printEnrollment(enrollment);
                        } catch (EntityNotFoundException exception) {
                            System.out.println(exception.getMessage());
                        }
                        break;
                    }

                    case MenuOptions.LIST_STUDENT_ENROLLMENTS: {
                        System.out.println("Enter student ID:");
                        String studentIdText = scanner.nextLine();
                        int studentId = InputValidator.parseInt(studentIdText, "Student ID");

                        try {
                            ArrayList<Enrollment> enrollments =
                                    enrollmentService.listEnrollmentsForStudent(studentId);
                            if (enrollments.isEmpty()) {
                                System.out.println("This student has no enrollments.");
                            } else {
                                for (Enrollment enrollment : enrollments) {
                                    printEnrollment(enrollment);
                                }
                            }
                        } catch (EntityNotFoundException exception) {
                            System.out.println(exception.getMessage());
                        }
                        break;
                    }

                    case MenuOptions.COMPLETE_ENROLLMENT: {
                        System.out.println("Enter enrollment ID to complete:");
                        String idText = scanner.nextLine();
                        int enrollmentId = InputValidator.parseInt(idText, "Enrollment ID");

                        try {
                            enrollmentService.changeEnrollmentStatus(
                                    enrollmentId, EnrollmentStatus.COMPLETED);
                            System.out.println("Enrollment with ID " + enrollmentId
                                    + " was completed.");
                        } catch (EntityNotFoundException exception) {
                            System.out.println(exception.getMessage());
                        }
                        break;
                    }

                    case MenuOptions.CANCEL_ENROLLMENT: {
                        System.out.println("Enter enrollment ID to cancel:");
                        String idText = scanner.nextLine();
                        int enrollmentId = InputValidator.parseInt(idText, "Enrollment ID");

                        try {
                            enrollmentService.changeEnrollmentStatus(
                                    enrollmentId, EnrollmentStatus.CANCELLED);
                            System.out.println("Enrollment with ID " + enrollmentId
                                    + " was cancelled.");
                        } catch (EntityNotFoundException exception) {
                            System.out.println(exception.getMessage());
                        }
                        break;
                    }

                    case MenuOptions.BACK_TO_MAIN:
                        enrollmentMenuRunning = false;
                        break;

                    default:
                        System.out.println("Please choose an option from 1 to 5.");
                }
            } catch (InvalidInputException exception) {
                System.out.println(exception.getMessage());
            }
        }
    }

    private static void printStudent(Student student) {
        System.out.println("ID: " + student.getId()
                + " | Name: " + student.getDisplayName()
                + " | Email: " + student.getEmail()
                + " | Active: " + student.isActive());
    }

    private static void printEnrollment(Enrollment enrollment) {
        System.out.println("Enrollment ID: " + enrollment.getId()
                + " | Student ID: " + enrollment.getStudentId()
                + " | Course ID: " + enrollment.getCourseId()
                + " | Date: " + enrollment.getEnrollmentDate()
                + " | Status: " + enrollment.getStatus());
    }
}
