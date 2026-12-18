package _04_Comparator_vs_Comparable._01_Comparator;

import java.util.ArrayList;
import java.util.List;

class Student
{
    int id;
    String name;

    public Student( int id , String name) {
        this.name = name;
        this.id = id;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}

public class _02_Class_Sort
{
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();

        students.add(new Student(1 , "Rahul"));
        students.add(new Student(2 , "amit"));
        students.add(new Student(3 , "prajwal"));

        // i want sort student by name length
        students.sort((a , b) -> b.name.length() - a.name.length());

        for(Student s : students)
        {
            System.out.println(s.id + "  " + s.name);
        }
    }
}
