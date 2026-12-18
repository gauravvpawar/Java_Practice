package _01_HashMap;

import java.util.HashMap;
import java.util.Objects;

class Person {
    int id;
    String name;

    Person(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // equals through we can check that object is already exist of class
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Person person = (Person) o;
        return id == person.id && Objects.equals(name, person.name);
    }

    // to find the index value of object
    @Override
    public int hashCode() {
        return Objects.hash(id, name);
    }
}

public class _03_HashCode_And_Equals_Work
{
    public static void main(String[] args) {
        HashMap<Person , String> map = new HashMap<>();
        Person p1 = new Person(101 , "Iman");
        Person p2 = new Person(101 , "Iman");

        map.put(p1, "Pune");
        map.put(p2 , "Mumbai"); // we're changing the old value it have to be size 1

        System.out.println(map.size());
        System.out.println(map.get(p1));
    }
}
