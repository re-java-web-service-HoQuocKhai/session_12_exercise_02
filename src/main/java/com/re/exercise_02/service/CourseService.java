package com.re.exercise_02.service;

import com.re.exercise_02.model.Course;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CourseService {
    private static final Logger logger = LoggerFactory.getLogger(CourseService.class);
    private final List<Course> courses = new ArrayList<>();
    private long currentId = 1;

    public List<Course> getAllCourses() {
        return new ArrayList<>(courses);
    }

    public Course getCourseById(Long id) {
        Optional<Course> course = courses.stream().filter(c -> c.getId().equals(id)).findFirst();
        if (course.isEmpty()) {
            logger.warn("Course with ID {} not found", id);
            throw new RuntimeException("Course not found with id: " + id);
        }
        return course.get();
    }

    public Course createCourse(Course course) {
        course.setId(currentId++);
        courses.add(course);
        logger.info("Created new course successfully: {}", course.getCourseName());
        return course;
    }

    public Course updateCourse(Long id, Course updatedCourse) {
        Course existingCourse = getCourseById(id);
        existingCourse.setCourseName(updatedCourse.getCourseName());
        existingCourse.setInstructor(updatedCourse.getInstructor());
        existingCourse.setDurationHours(updatedCourse.getDurationHours());
        existingCourse.setFee(updatedCourse.getFee());
        logger.info("Updated course successfully: {}", existingCourse.getCourseName());
        return existingCourse;
    }

    public void deleteCourse(Long id) {
        Course course = getCourseById(id);
        courses.remove(course);
    }
}
