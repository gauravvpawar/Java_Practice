package _04_Comparator_vs_Comparable._02_Comparable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Student implements Comparable<Student>
{
    String name;
    float marks;

    public Student(String name, float marks) {
        this.name = name;
        this.marks = marks;
    }

    // custom sorting for the object
    // 70 80
    // have to return 80 to show desc
    @Override
    public int compareTo(Student s) {
        return (int) (s.marks - this.marks);
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", marks=" + marks +
                '}';
    }
}

public class Main
{
    public static void main(String[] args) {
        List<Student> list = new ArrayList<>();
        list.add(new Student("Shrutik" , 58));
        list.add(new Student("Dishant" , 70));
        list.add(new Student("Gaurav" , 89));

        System.out.println(list);

        Collections.sort(list);

        System.out.println("After Custom sort : ");
        System.out.println(list);
    }
}
