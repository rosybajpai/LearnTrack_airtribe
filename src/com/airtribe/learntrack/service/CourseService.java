package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.enums.CourseStatus;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.repository.CourseRepository;
import com.airtribe.learntrack.util.IdGenerator;

import java.util.ArrayList;

public class CourseService {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public Course addCourse(String courseName, String description, int durationInWeeks) {
        int courseId = IdGenerator.getNextCourseId();
        Course course = new Course(courseId, courseName, description, durationInWeeks);
        courseRepository.saveCourse(course);
        return course;
    }

    public ArrayList<Course> listCourses() {
        return courseRepository.findAllCourses();
    }

    public Course findCourseById(int courseId) {
        Course course = courseRepository.findCourseById(courseId);
        if (course == null) {
            throw new EntityNotFoundException("The Course with ID" + " " + courseId + " " + "was not found");
        }
        return course;
    }

    public void changeCourseStatus(int courseId, CourseStatus courseStatus) {
        Course course = findCourseById(courseId);
        if (courseStatus == null) {
            throw new IllegalArgumentException("Course status cannot be null.");
        }

        switch (courseStatus) {
            case ACTIVE:
                course.setActive(true);
                break;
            case INACTIVE:
                course.setActive(false);
                break;
            default:
                throw new IllegalArgumentException("Unsupported course status: " + courseStatus);
        }
    }


}
