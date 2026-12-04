package com.college.dao;

import com.college.entity.Course;
import com.college.entity.Department;
import com.college.entity.Student;
import com.college.entity.Teacher;
import com.college.service.CourseService;
import com.college.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import java.util.ArrayList;
import java.util.List;

public class CourseDao {

    SessionFactory factory = HibernateUtil.getSessionFactory();

    public boolean courseExists(String name) {

        try(Session session = factory.openSession()) {

            String hql = "from Course where name = :name";

            Course course = session.createQuery(hql, Course.class)
                    .setParameter("name",name)
                    .uniqueResult();

            return course != null;
        }

    }

    public void setCourse(Course course, int departmentId, int teacherId) {

        Transaction transaction = null;

        try(Session session = factory.openSession()) {

            transaction = session.beginTransaction();

            String hql1 = "from Department where departmentId = :departmentId";
            String hql2 = "from Teacher where teacherId = :teacherId";

            Department department = session.createQuery(hql1, Department.class)
                    .setParameter("departmentId",departmentId)
                    .uniqueResult();

            Teacher teacher = session.createQuery(hql2, Teacher.class)
                    .setParameter("teacherId",teacherId)
                    .uniqueResult();

            course.setDepartment(department);
            course.setTeacher(teacher);

            session.persist(course);

            transaction.commit();

            System.out.println("Course Added Successfully");

        } catch (Exception e) {

            if(transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            e.printStackTrace();
        }
    }

    public void showCourses() {

        try(Session session = factory.openSession()) {

            List<Course> courseList = session
                    .createQuery("from Course", Course.class)
                    .list();

            for(Course course: courseList) {

                System.out.println(course.toString());

            }
        }
    }

    public void showCourses(int id) {

        try(Session session = factory.openSession()) {

            Course course = session.find(Course.class,id);

            if(course == null) {
                throw new IllegalArgumentException("Invalid Course Id");
            }

            System.out.println(course.toString());

        }
    }

    public void updateCourse(int id, String newName) {

        Transaction transaction = null;

        try(Session session = factory.openSession()){

            transaction = session.beginTransaction();

            Course course = session.find(Course.class,id);

            course.setName(newName);

            transaction.commit();

            System.out.println("Course Updated Successfully");

        } catch (Exception e) {

            if(transaction != null) {
                transaction.rollback();
            }

            e.printStackTrace();
        }
    }

    public void deleteCourse(int id) {

        Transaction transaction = null;

        try(Session session = factory.openSession()){

            transaction = session.beginTransaction();

            Course course = session.find(Course.class,id);

            if(course == null) {
                throw new IllegalArgumentException("Invalid Course Id");
            }

            List<Student> students = new ArrayList<>(course.getStudents());

            for(Student student: students) {

                student.getCourses().remove(course);
                course.getStudents().remove(student);

            }

            session.remove(course);

            transaction.commit();

            System.out.println("Course removed successfully");

        } catch (Exception e) {

            if(transaction != null) {

                transaction.rollback();
            }

            e.printStackTrace();
        }
    }

    public void showEnrolledStudents(int id) {

        try(Session session = factory.openSession()) {

            Course course = session.find(Course.class,id);

            List<Student> students = course.getStudents();

            for(Student student: students) {

                System.out.println(student.getName());

            }
        }
    }

    public void assignTeacher(int courseId, int teacherId) {

        Transaction transaction = null;

        try(Session session = factory.openSession()){

            transaction = session.beginTransaction();

            Course course = session.find(Course.class,courseId);
            Teacher teacher = session.find(Teacher.class,teacherId);

            if(course != null && teacher != null){

                if(course.getTeacher() == null) {

                    course.setTeacher(teacher);

                    transaction.commit();

                    System.out.println("Teacher Assigned Successfully");

                }

            } else if(teacher == null){

                throw new IllegalArgumentException("Invalid teacher Id");

            } else {

                throw new IllegalArgumentException("Invalid Course id");

            }

        } catch (Exception e) {

            if(transaction != null) {

                transaction.rollback();

            }

            e.printStackTrace();

        }
    }
}
