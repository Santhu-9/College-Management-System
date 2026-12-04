package com.college.dao;

import com.college.entity.Course;
import com.college.entity.Teacher;
import com.college.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import java.util.ArrayList;
import java.util.List;

public class TeacherDao {

    SessionFactory factory = HibernateUtil.getSessionFactory();

    public void addTeacher(Teacher teacher) {

        Transaction transaction = null;

        try(Session session = factory.openSession()){

            transaction = session.beginTransaction();

            session.persist(teacher);

            transaction.commit();

            System.out.println("Teacher added");

        } catch (Exception e) {

            if(transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            e.printStackTrace();
        }

    }

    public boolean checkTeacher(String name) {

        try(Session sesion = factory.openSession()) {

            String hql = "from Teacher where name = :name";

            Teacher teacher = sesion.createQuery(hql, Teacher.class)
                    .setParameter("name",name)
                    .uniqueResult();

            return teacher != null;
        }
    }

    public void showTeachers() {

        try(Session session = factory.openSession()) {

            List<Teacher> teacherList = session
                    .createQuery("from Teacher", Teacher.class)
                    .list();

            for(Teacher teacher: teacherList) {

                System.out.println(teacher.toString());
            }
         }
    }

    public void showTeachers(int id) {

        try(Session session = factory.openSession()) {

            Teacher teacher = session.find(Teacher.class,id);

            if(teacher == null) {
                throw new IllegalArgumentException("Invalid teacher id");
            }

            System.out.println(teacher.toString());
         }
    }

    public void updateTeacher(int id, String newName) {

        Transaction transaction = null;

        try(Session session = factory.openSession()){

            transaction = session.beginTransaction();

            Teacher teacher = session.find(Teacher.class,id);

            if(teacher == null) {
                throw new IllegalArgumentException("Invalid teacher id");
            }

            teacher.setName(newName);

            transaction.commit();

            System.out.println("Teacher updated successfully");

        } catch (Exception e) {

            if(transaction != null) {
                transaction.rollback();
            }

            e.printStackTrace();
        }
    }

    public void deleteTeacher(int id) {

        Transaction transaction = null;

        try(Session session = factory.openSession()) {

            transaction = session.beginTransaction();

            Teacher teacher = session.find(Teacher.class,id);

            if(teacher == null){
                throw new IllegalArgumentException("Invalid teacher id");
            }

            List<Course> courses = new ArrayList<>(teacher.getCourses());

            for(Course course: courses) {

                course.setTeacher(null);
                teacher.getCourses().remove(course);

            }

            session.remove(teacher);

            transaction.commit();

            System.out.println("Teacher removed successfully");

        } catch (Exception e) {

            if(transaction != null) {
                transaction.rollback();
            }

            e.printStackTrace();

        }
    }

    public void teacherCourses(int id) {

        try(Session session = factory.openSession()) {

            Teacher teacher = session.find(Teacher.class,id);

            List<Course> courses = teacher.getCourses();

            for(Course course: courses) {

                System.out.println(course.toString());

            }
        }
    }
}
