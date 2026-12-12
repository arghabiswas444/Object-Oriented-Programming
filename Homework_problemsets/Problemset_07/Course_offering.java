package Homework_problemsets.Problemset_07;
class Student {
    long ID;
    String Name, Program;

    Student(long id, String name, String program) {
        ID = id;
        Name = name;
        Program = program;
    }
}

class Instructor {
    long ID;
    String Name, Department, Title;

    Instructor(long id, String name, String dept, String title) {
        ID = id;
        Name = name;
        Department = dept;
        Title = title;
    }
}

class Course {
    long ID;
    String Syllabus, Title, Credits, Prerequisite;

    Course(long id, String syllabus, String title, String credits, String pre) {
        ID = id;
        Syllabus = syllabus;
        Title = title;
        Credits = credits;
        Prerequisite = pre;
    }
}

class CourseOffering {
    Student student;
    Instructor instructor;
    Course course;

    long StudentID, InstructorID, CourseID;
    String Time, Semester;
    int SectionNo, RoomId, Year;

    CourseOffering(Student s, Instructor i, Course c,
                   String time, int sec, int room, int year, String sem) {

        student = s;
        instructor = i;
        course = c;

        StudentID = s.ID;
        InstructorID = i.ID;
        CourseID = c.ID;

        Time = time;
        SectionNo = sec;
        RoomId = room;
        Year = year;
        Semester = sem;
    }

    void show() {
        System.out.println("Student: " + student.Name + " (" + StudentID + ")");
        System.out.println("Program: " + student.Program);

        System.out.println("Instructor: " + instructor.Name + " (" + InstructorID + ")");
        System.out.println("Department: " + instructor.Department);
        System.out.println("Title: " + instructor.Title);

        System.out.println("Course: " + course.Title + " (" + CourseID + ")");
        System.out.println("Syllabus: " + course.Syllabus);
        System.out.println("Credits: " + course.Credits);
        System.out.println("Prerequisite: " + course.Prerequisite);

        System.out.println("Time: " + Time);
        System.out.println("Section No: " + SectionNo);
        System.out.println("Room ID: " + RoomId);
        System.out.println("Year: " + Year);
        System.out.println("Semester: " + Semester);
    }
}

public class Course_offering {
    public static void main(String[] args) {

        Student s = new Student(101, "Rahim", "CSE");

        Instructor i = new Instructor(201, "Karim", "CSE", "Lecturer");

        Course c = new Course(301, "Java and Classes", "OOP", "3", "Programming");

        CourseOffering o = new CourseOffering(
                s, i, c, "10:00 AM", 1, 302, 2026, "FA"
        );

        o.show();
    }
}