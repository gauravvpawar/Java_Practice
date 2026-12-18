package _01_List._01_ArrrayList;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class _05_Remove_work
{
    public static void main(String[] args) {
        ArrayList<Integer> num = new ArrayList<>();
        num.add(1);
        num.add(2);
        num.add(3);

        // print the object
        // iterator though just you can go forward
        Iterator al  = num.iterator();
        while (al.hasNext())
        {
            System.out.println(al.next());
        }

        // through list iterator we can go backword
         ListIterator li= num.listIterator();

        while (li.hasNext())
        {
            System.out.println(li.next());
        }

        System.out.println("we can go previous");
        // we can go previous
        while (li.hasPrevious())
        {
            System.out.println(li.previous());
        }

        System.out.println("------------------------------");

        num.remove(2);// it gets as index
        System.out.println(num);

        List<String> fruits = new ArrayList<>();
        fruits.add("Apple");
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Papaya");

        fruits.remove("Apple");
        System.out.println(fruits);
    }
}
