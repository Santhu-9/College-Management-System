package com.college.service;

import com.college.dao.DepartmentDao;
import com.college.entity.Department;

public class DepartmentService {

    DepartmentDao dao = new DepartmentDao();

    public boolean departmentExists(String name) {

        return dao.checkDepartment(name);

    }

    public void addDepartment(Department department) {

        if (department.getName() == null || department.getName().isBlank()) {

            throw new IllegalArgumentException("Department Name Should not be empty");

        }

        dao.addDepartment(department);

    }

    public void showDepartments() {

        dao.showDepartments();

    }

    public void showDepartments(int id) {

        dao.showDepartments(id);

    }

    public void deleteDepartment(int id) {

        dao.deleteDepartment(id);

    }

    public void showDepartmentStudents(int id) {

        dao.showDepartmentStudents(id);
    }

    public void showDepartmentCourses(int id) {

        dao.showDepartmentCourses(id);

    }
}
