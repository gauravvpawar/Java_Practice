package _01_List._05_CopyOnWriteArrayList;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class _02_With_CopyWriteOnArray
{
    public static void main(String[] args) {
        // copyOnWriteArrayList is thread safe
        List<String> list = new CopyOnWriteArrayList<>();
        // using copyOnWrite Array it add while reading it
        // old -> new -> make changes
        // old = new
        list.add("Milk");
        list.add("eggs");
        list.add("apple");
        list.add("vegetables");

        for (String s : list)
        {
            System.out.println(s);

            if(s.equals("eggs"))
            {
                list.add("butter"); // it does not throw exception while concurrent modify
                System.out.println("Butter added successfully");
            }
        }

        System.out.println(list);
    }
}
