package _01_List._05_CopyOnWriteArrayList;

import java.util.ArrayList;
import java.util.List;

public class _01_Without_CopyOnWriteList
{
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();

        // if we read and write at single time it throws concurrent modification exception

        list.add("Milk");
        list.add("eggs");
        list.add("apple");
        list.add("vegetables");

        for (String s : list)
        {
            System.out.println(s);

            if(s.equals("eggs"))
            {
                list.add("butter"); // add while reading throws the exception
                // concurrentModification Exception
                System.out.println("Butter added successfully");
            }
        }

        System.out.println(list);
    }
}
