package com.college;

import com.college.entity.*;
import com.college.service.*;

import java.util.*;

public class main {

    static void main() {

        StudentService studentService = new StudentService();
        DepartmentService departmentService = new DepartmentService();
        TeacherService teacherService = new TeacherService();
        CourseService courseService = new CourseService();

        Scanner sc = new Scanner(System.in);

        boolean menu = true;

        while (menu) {

            System.out.println("\n");
            System.out.println("      COLLEGE MANAGEMENT SYSTEM ");
            System.out.println("==========================================");
            System.out.println("1. Student Management");
            System.out.println("2. Department Management");
            System.out.println("3. Course Management");
            System.out.println("4. Teacher Management");
            System.out.println("5. Exit");
            System.out.println("==========================================\n");

            System.out.print("Enter your Choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1: {

                    boolean loggedIn = true;

                    while (loggedIn) {

                        System.out.println("========== STUDENT MANAGEMENT ==========");

                        System.out.println("1. Register New Student");
                        System.out.println("2. View All Students");
                        System.out.println("3. Search Student by ID");
                        System.out.println("4. Update Student Details");
                        System.out.println("5. Delete Student");
                        System.out.println("6. View Student Profile");
                        System.out.println("7. Back to Main Menu\n");

                        System.out.print("Enter your choice:");
                        int choice1 = sc.nextInt();
                        sc.nextLine();

                        switch (choice1) {

                            case 1: {

                                System.out.print("Enter Student Name: ");
                                String name = sc.nextLine();

                                boolean email = true;
                                String emailAdd = null;

                                while (email) {

                                    System.out.print("Enter Email: ");
                                    emailAdd = sc.nextLine();

                                    if (!studentService.emailExists(emailAdd)) email = false;

                                }

                                System.out.print("Enter age: ");
                                int age = sc.nextInt();
                                sc.nextLine();

                                System.out.print("Enter Address: ");
                                String address = sc.nextLine();

                                departmentService.showDepartments();
                                System.out.print("Select Department: ");
                                int departmentId = sc.nextInt();

                                courseService.showCourses();
                                System.out.print("How many Courses you want: ");
                                int noOfCourse = sc.nextInt();

                                List<Integer> courseIds = new ArrayList<>();

                                for (int i = 0; i < noOfCourse; i++) {

                                    System.out.print("Enter Course id " + (i + 1) + " : ");
                                    int idNo = sc.nextInt();
                                    courseIds.add(idNo);

                                }

                                Student student = new Student(name, emailAdd, age);
                                StudentProfile profile = new StudentProfile(address);

                                studentService.setStudent(student, profile, departmentId, courseIds);

                                break;
                            }

                            case 2:

                                studentService.showStudents();
                                break;

                            case 3, 6: {

                                System.out.print("Enter Student id: ");
                                int id = sc.nextInt();

                                studentService.showStudents(id);
                                break;

                            }

                            case 4: {

                                System.out.print("Enter old Email: ");
                                String oldEmail = sc.nextLine();

                                if (!studentService.emailExists(oldEmail)) {

                                    System.out.println("Invalid Email address");
                                    break;
                                }

                                System.out.print("Enter new Email: ");
                                String newEmail = sc.nextLine();

                                studentService.updateEmail(oldEmail, newEmail);

                                break;
                            }

                            case 5: {

                                System.out.print("Enter Student id: ");
                                int id = sc.nextInt();

                                studentService.deleteStudent(id);
                                break;

                            }

                            case 7: loggedIn = false;

                            default: System.out.println("Invalid Choice");

                        }
                    }

                    break;
                }

                case 2: {

                    boolean loggedIn = true;

                    while (loggedIn) {

                        System.out.println("========== DEPARTMENT MANAGEMENT ==========");

                        System.out.println("1. Add Department");
                        System.out.println("2. View All Departments");
                        System.out.println("3. Search Department");
                        System.out.println("4. Delete Department");
                        System.out.println("5. View Department Students");
                        System.out.println("6. View Department Courses");
                        System.out.println("7. Back to Main Menu\n");

                        System.out.print("Enter your choice:");
                        int choice2 = sc.nextInt();
                        sc.nextLine();

                        switch (choice2) {

                            case 1: {

                                System.out.print("Department Name: ");
                                String name = sc.nextLine();

                                if (departmentService.departmentExists(name)) {
                                    System.out.println("Department Already Exists");
                                    break;
                                }

                                Department department = new Department(name);
                                departmentService.addDepartment(department);
                                break;

                            }

                            case 2:

                                departmentService.showDepartments();
                                break;

                            case 3: {

                                System.out.print("Enter department Id: ");
                                int id = sc.nextInt();

                                departmentService.showDepartments(id);
                                break;

                            }

                            case 4: {

                                departmentService.showDepartments();

                                System.out.print("Enter department id: ");
                                int id = sc.nextInt();

                                departmentService.deleteDepartment(id);
                                break;

                            }

                            case 5: {

                                departmentService.showDepartments();

                                System.out.print("Select Department Id: ");
                                int id = sc.nextInt();

                                departmentService.showDepartmentStudents(id);
                                break;

                            }

                            case 6: {

                                departmentService.showDepartments();

                                System.out.print("Select Department Id: ");
                                int id = sc.nextInt();

                                departmentService.showDepartmentCourses(id);
                                break;

                            }

                            case 7: loggedIn = false;

                            default: System.out.println("Invalid Choice");

                        }
                    }

                    break;
                }

                case 3: {

                    boolean loggedIn = true;

                    while (loggedIn) {

                        System.out.println("========== COURSE MANAGEMENT ==========");

                        System.out.println("1. Add New Course");
                        System.out.println("2. View All Courses");
                        System.out.println("3. Search Course");
                        System.out.println("4. Update Course");
                        System.out.println("5. Delete Course");
                        System.out.println("6. Assign Teacher");
                        System.out.println("7. View Enrolled Students");
                        System.out.println("8. Back to Main Menu\n");

                        System.out.print("Enter your choice:");
                        int choice3 = sc.nextInt();
                        sc.nextLine();

                        switch (choice3) {

                            case 1: {

                                System.out.print("Enter Courses Name: ");
                                String name = sc.nextLine();

                                if (courseService.courseExists(name)) {

                                    System.out.println("Course Already Exists");
                                    loggedIn = false;
                                    break;

                                }

                                departmentService.showDepartments();
                                System.out.print("Select Department: ");
                                int departmentId = sc.nextInt();

                                teacherService.showTeachers();
                                System.out.print("Select Teacher: ");
                                int teacherId = sc.nextInt();

                                Course course = new Course(name);
                                courseService.setCourse(course, departmentId, teacherId);
                                break;

                            }

                            case 2:

                                courseService.showCourses();
                                break;

                            case 3: {

                                System.out.print("Enter Course id: ");
                                int id = sc.nextInt();

                                courseService.showCourses(id);
                                break;

                            }

                            case 4: {

                                System.out.print("Enter Course id: ");
                                int id = sc.nextInt();
                                sc.nextLine();

                                courseService.showCourses(id);

                                System.out.print("Enter new Name: ");
                                String newName = sc.nextLine();

                                courseService.updateCourse(id,newName);
                                break;

                            }

                            case 5: {

                                System.out.print("Enter Course id: ");
                                int id = sc.nextInt();

                                courseService.deleteCourse(id);
                                break;

                            }

                            case 6: {

                                System.out.print("Enter Course id: ");
                                int courseId = sc.nextInt();

                                teacherService.showTeachers();

                                System.out.print("Select Teacher id: ");
                                int teacherId = sc.nextInt();

                                courseService.assignTeacher(courseId,teacherId);
                                break;

                            }

                            case 7: {

                                courseService.showCourses();

                                System.out.print("Enter Course id: ");
                                int id = sc.nextInt();

                                courseService.showEnrolledStudents(id);
                                break;

                            }
                            case 8:
                                loggedIn = false;

                            default: System.out.println("Invalid Choice");

                        }
                    }

                    break;

                }

                case 4: {

                    boolean loggedIn = true;

                    while (loggedIn) {

                        System.out.println("========== TEACHER MANAGEMENT ==========");

                        System.out.println("1. Add Teacher");
                        System.out.println("2. View All Teachers");
                        System.out.println("3. Search Teacher");
                        System.out.println("4. Update Teacher");
                        System.out.println("5. Delete Teacher");
                        System.out.println("6. View Teacher Courses");
                        System.out.println("7. Back to Main Menu\n");

                        System.out.print("Enter your choice:");
                        int choice4 = sc.nextInt();
                        sc.nextLine();

                        switch (choice4) {

                            case 1: {

                                System.out.print("Enter Teacher Name: ");
                                String name = sc.nextLine();

                                if (teacherService.teacherExists(name)) {
                                    System.out.println("Teacher Already Exists");
                                    loggedIn = false;
                                    break;
                                }

                                Teacher teacher = new Teacher(name);
                                teacherService.addTeacher(teacher);

                                break;
                            }

                            case 2:

                                teacherService.showTeachers();
                                break;

                            case 3: {

                                System.out.print("Enter teacher Id: ");
                                int id = sc.nextInt();

                                teacherService.showTeachers(id);
                                break;

                            }

                            case 4: {

                                System.out.print("Enter teacher id: ");
                                int id = sc.nextInt();
                                sc.nextLine();

                                System.out.print("Enter new Name: ");
                                String newName = sc.nextLine();

                                teacherService.updateTeacher(id,newName);
                                break;

                            }

                            case 5: {

                                teacherService.showTeachers();

                                System.out.print("Select teacher id: ");
                                int id = sc.nextInt();

                                teacherService.deleteTeacher(id);
                                break;

                            }

                            case 6: {

                                teacherService.showTeachers();

                                System.out.print("Select teacher id: ");
                                int id = sc.nextInt();

                                teacherService.teacherCourses(id);
                                break;

                            }

                            case 7:
                                loggedIn = false;

                            default: System.out.println("Invalid Choice");

                        }
                    }

                    break;
                }

                case 5:

                    menu = false;
                    break;

                default: System.out.println("Invalid Choice");
            }

        }

    }
}
