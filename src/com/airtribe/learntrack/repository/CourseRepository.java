package com.airtribe.learntrack.repository;

import com.airtribe.learntrack.entity.Course;


import java.util.ArrayList;

public class CourseRepository {
    private final ArrayList<Course> courses;

    public CourseRepository() {
        this.courses = new ArrayList<>();

    }

    public void saveCourse(Course course){
        courses.add(course);
    }

    public Course findCourseById(int id) {
        for (Course course: courses){
            if(course.getId() == id){
                return course;
            }
        }
        return null;
    }

    public ArrayList<Course> findAllCourses(){
        return new ArrayList<>(courses);

    }

}
