package _01_List;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.Vector;

public class _02_ArrayList_vs_Vector
{
    public static void main(String[] args) {
        // Arraylist
        // arraylist is not legacy class
        // arraylist is not thread safe
        // arraylist was introduce in collection framework
        // arraylist we can get object through index
        ArrayList<Integer> al = new ArrayList<>();
        al.add(10);
        al.add(20);
        al.add(30);
        System.out.println(al);

        // vector
        // vector is legacy class
        // vector is introduced in java 1.0
        // vector is thread safe
        // means it is synchronised it can access the multiple object at same time
        // vector is slow as compare to arraylist
        Vector<Integer> vector = new Vector<>();
        vector.add(11);
        vector.add(22);
        vector.add(33);
        System.out.println(vector);

        ListIterator li = vector.listIterator();
        while (li.hasNext())
            System.out.println(li.next());

        // for both arraylist and vector we can iterate through forward and backward using listIterator
        // vector is thread safe due to when multiple thread access the same resource then output might be wrong

//        by using Arraylist size might get wrong
//        List<Integer> list = new ArrayList<>();

        List<Integer> list = new Vector<>();

        Thread t1 = new Thread(() -> {
            for(int i = 1;i<=1000;i++)
            {
                list.add(i);
            }
        }) ;

        Thread t2 = new Thread(() -> {
            for(int j = 1;j<=1000;j++)
            {
                list.add(j);
            }
        });

        t1.start();
        t2.start();

        try{
            t1.join();
            t2.join();
        }catch (Exception e) {};

        System.out.println("size : " + list.size());
        System.out.println("done");

    }
}
