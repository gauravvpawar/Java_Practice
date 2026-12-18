package _01_List._01_ArrrayList;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class _04_Store_Array_as_list
{
    public static void main(String[] args) {
        List<Integer> al = new ArrayList<>();
        al.add(10);
        al.add(20);
        al.add(30);

        System.out.println(al);
        System.out.println(al.getClass());

        al.add(2, 100);
        System.out.println(al);

        List<String> fruits = Arrays.asList("Orange" , "Mango" , "Banana");
        System.out.println(fruits);
        System.out.println(fruits.getClass());
        fruits.add(2 , "Kiwi");
        System.out.println(fruits);

        String day[] = {"Monday" , "Tuesday" , "Wednesday"};
        List<String> Day = Arrays.asList(day);
        System.out.println(day);
        System.out.println(day.getClass());

    }
}
