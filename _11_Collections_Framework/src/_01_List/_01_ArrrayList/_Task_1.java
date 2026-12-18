package _01_List._01_ArrrayList;

import java.util.Arrays;
import java.util.List;

public class _Task_1
{
    public static void main(String[] args) {
        List<String> fruits = Arrays.asList("orange" , "banana", "apple");

        for(String s : fruits)
        {
            if(fruits.equals("apple"))
            {
                fruits.remove("apple");
            }
        }

        System.out.println(fruits);
    }
}
