package com.college.dao;

import com.college.entity.Course;
import com.college.entity.Department;
import com.college.entity.Student;
import com.college.entity.StudentProfile;
import com.college.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import java.util.*;

public class StudentDao {

     SessionFactory factory = HibernateUtil.getSessionFactory();

     public void showStudents(int id) {

         try(Session session = factory.openSession()) {

             Student student = session.find(Student.class,id);

             if(student == null) {
                 throw new IllegalArgumentException("Invalid Student Id");
             }

             System.out.println(student.toString());
         }

     }

    public void showStudents() {

        try(Session session = factory.openSession()) {

            List<Student> students = session
                    .createQuery("FROM Student", Student.class)
                    .list();

            for (Student student : students){
                System.out.println(student.toString());
            }
        }
    }

    public void findStudent(int id) {

        try(Session session = factory.openSession()) {

            Student student = session.find(Student.class,id);

            if(student == null) System.out.println("Student Not Found");

            System.out.println(student.toString());

        }
    }

    public boolean emailExists(String emailAdd) {

        try(Session session = factory.openSession()) {

            String hql = "from Student where email = :email";

            Student student = session.createQuery(hql, Student.class)
                    .setParameter("email",emailAdd)
                    .uniqueResult();

            return student != null;

        }
    }

    public void setStudent(Student student, StudentProfile profile, int departmentId, List<Integer> courseIds) {

        Transaction transaction = null;

        try(Session session = factory.openSession()) {

            transaction = session.beginTransaction();

            student.setStudentProfile(profile);
            profile.setStudent(student);

            Department department = session.find(Department.class,departmentId);

            if(department == null) {
                throw new IllegalArgumentException("Invalid Deparment Id");
            }

            student.setDepartment(department);

            int length = courseIds.size();

            List<Course> courseList = new ArrayList<>();

            for (int i = 0; i < length; i++) {

                Course course = session.get(Course.class,courseIds.get(i));

                if(course != null) {
                    courseList.add(course);
                }

            }

            student.setCourses(courseList);

            session.persist(student);

            transaction.commit();

            System.out.println("Student Added Successfully");

        }catch (Exception e) {

            if(transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            e.printStackTrace();
        }
    }

    public void updateEmail(String oldEmail, String newEmail) {

         Transaction transaction = null;

         try(Session session = factory.openSession()) {

             transaction = session.beginTransaction();

             String hql = "from Student where email = :email";

             Student student = session
                     .createQuery(hql, Student.class)
                     .setParameter("email", oldEmail)
                     .uniqueResult();

             student.setEmail(newEmail);

             transaction.commit();

             System.out.println("Email updated Successfully");

         } catch (Exception e) {

             if(transaction != null && transaction.isActive()) {
                 transaction.rollback();
             }

             e.printStackTrace();
         }
    }

    public void deleteStudent(int id) {

         Transaction transaction = null;

         try(Session session = factory.openSession()) {

             transaction = session.beginTransaction();

             Student student = session.find(Student.class,id);

             if(student == null) {
                 throw new IllegalArgumentException("Student Not found");
             }

             session.remove(student);

             transaction.commit();

             System.out.println("Student deleted Successfully");

         } catch (Exception e) {

             if(transaction != null) {
                 transaction.rollback();
             }

             e.printStackTrace();
         }
    }
}
