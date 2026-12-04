package com.college.dao;

import com.college.entity.Course;
import com.college.entity.Department;
import com.college.entity.Student;
import com.college.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import java.util.*;

public class DepartmentDao {

    SessionFactory factory = HibernateUtil.getSessionFactory();

    public boolean checkDepartment(String name) {

        try (Session session = factory.openSession()) {

            String hql = "from Department where name = :name";

            Department department = session.createQuery(hql, Department.class)
                    .setParameter("name", name)
                    .uniqueResult();

            return department != null;

        }
    }

    public void addDepartment(Department department) {

        Transaction transaction = null;

        try (Session session = factory.openSession()){

            transaction = session.beginTransaction();

            session.persist(department);

            transaction.commit();

            System.out.println("Department added");

        } catch (Exception e){

            if(transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            e.printStackTrace();
        }

    }

    public void showDepartments() {

        try(Session session = factory.openSession()) {

            List<Department> departmentList = session
                    .createQuery("from Department", Department.class)
                    .list();

            for(Department department: departmentList) {

                System.out.println(department.toString());

            }
        }
    }

    public void showDepartments(int id) {

        try (Session session = factory.openSession()){

            Department department = session.find(Department.class,id);

            if(department == null) {
                throw new IllegalArgumentException("Department Not Found");
            }

            System.out.println(department.toString());
        }
    }

    public void deleteDepartment(int id) {

        Transaction transaction = null;

        try(Session session = factory.openSession()){

            transaction = session.beginTransaction();

            Department department = session.find(Department.class,id);

            if(department == null) {
                throw new IllegalArgumentException("Invalid Department id");
            }

            session.remove(department);

            transaction.commit();

            System.out.println("Department Removed Successfully");

        } catch (Exception e) {

            if(transaction != null) {
                transaction.rollback();
            }

            e.printStackTrace();
        }
    }

    public void showDepartmentStudents(int id) {

        try(Session session = factory.openSession()) {

            Department department = session.find(Department.class,id);

            if(department == null) {
                throw new IllegalArgumentException("Invalid Department id");
            }

            List<Student> studentList = department.getStudents();

            for(Student student: studentList) {

                System.out.println(student.getName());

            }
        }
    }

    public void showDepartmentCourses(int id) {

        try(Session session = factory.openSession()) {

            Department department = session.find(Department.class,id);

            if(department == null) {
                throw new IllegalArgumentException("Invalid Department id");
            }

            List<Course> courseList = department.getCourses();

            for(Course course: courseList){

                System.out.println(course.getName());

            }
        }
    }
}
