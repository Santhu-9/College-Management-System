package com.college.service;

import com.college.dao.CourseDao;
import com.college.entity.Course;

public class CourseService {

    CourseDao dao = new CourseDao();

    public boolean courseExists(String name) {

        return dao.courseExists(name);

    }

    public void setCourse(Course course, int departmentId, int teacherId) {

        if (course.getName() == null || course.getName().isBlank()) {
            throw new IllegalArgumentException("Course Name should not be empty");
        }

        dao.setCourse(course, departmentId, teacherId);

    }

    public void showCourses() {

        dao.showCourses();

    }

    public void showCourses(int id) {

        dao.showCourses(id);

    }

    public void updateCourse(int id, String newName) {

        dao.updateCourse(id,newName);

    }

    public void deleteCourse(int id) {

        dao.deleteCourse(id);

    }

    public void showEnrolledStudents(int id) {

        dao.showEnrolledStudents(id);

    }

    public void assignTeacher(int courseId, int teacherId) {

        dao.assignTeacher(courseId,teacherId);

    }
}
