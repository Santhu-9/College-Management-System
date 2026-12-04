package com.college.service;

import com.college.dao.TeacherDao;
import com.college.entity.Teacher;

public class TeacherService {

    TeacherDao dao = new TeacherDao();

    public void addTeacher(Teacher teacher) {

        if(teacher.getName() == null || teacher.getName().isBlank()) {
            throw new IllegalArgumentException("Teacher Name Should not be empty");
        }

        dao.addTeacher(teacher);
    }

    public boolean teacherExists(String name) {

        return dao.checkTeacher(name);

    }

    public void showTeachers() {

        dao.showTeachers();

    }

    public void showTeachers(int id) {

        dao.showTeachers(id);

    }

    public void updateTeacher(int id, String newName) {

        dao.updateTeacher(id,newName);

    }

    public void deleteTeacher(int id) {

        dao.deleteTeacher(id);

    }

    public void teacherCourses(int id) {

        dao.teacherCourses(id);

    }
}
