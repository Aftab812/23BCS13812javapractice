package Aftab;
import java.io.*;
import java.util.*;

class Student implements Serializable {
    private int studentID;
    private String name;
    private String grade;

    public Student(int studentID, String name, String grade) {
        this.studentID = studentID;
        this.name = name;
        this.grade = grade;
    }

    public String toString() {
        return "ID: " + studentID + ", Name: " + name + ", Grade: " + grade;
    }
}

public class MultiStudentSerialization {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();
        students.add(new Student(101, "Aftab", "A"));
        students.add(new Student(102, "Rahul", "B"));
        students.add(new Student(103, "Sneha", "A+"));

        try {
            ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("students.ser"));
            out.writeObject(students);
            out.close();

            ObjectInputStream in = new ObjectInputStream(new FileInputStream("students.ser"));
            List<Student> deserializedStudents = (List<Student>) in.readObject();
            in.close();

            for (Student s : deserializedStudents) {
                System.out.println(s);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
