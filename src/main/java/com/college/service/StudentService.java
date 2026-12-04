package com.college.service;

import com.college.dao.StudentDao;
import com.college.entity.Student;
import com.college.entity.StudentProfile;

import java.util.List;

public class StudentService {

    StudentDao dao = new StudentDao();

    public void showStudents(int id) {

        dao.showStudents(id);

    }

    public void showStudents() {
        dao.showStudents();
    }

    public void findStudent(int id) {
        dao.findStudent(id);
    }

    public boolean emailExists(String emailAdd) {

        return dao.emailExists(emailAdd);

    }

    public void setStudent(Student student, StudentProfile profile, int departmentId, List<Integer> courseIds) {

        if(student.getName() == null || student.getName().isBlank()) {

            throw new IllegalArgumentException("Student Name should not be empty");

        }

        dao.setStudent(student,profile,departmentId,courseIds);
    }

    public void updateEmail(String oldEmail, String newEmail) {

        dao.updateEmail(oldEmail,newEmail);

    }

    public void deleteStudent(int id) {

        dao.deleteStudent(id);

    }
}
