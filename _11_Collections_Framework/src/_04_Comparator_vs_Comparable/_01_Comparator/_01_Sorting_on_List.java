package _04_Comparator_vs_Comparable._01_Comparator;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

class MyComparator1 implements Comparator<Integer>
{
    // 2 1
    // 2 -> want in decreasing order
    @Override
    public int compare(Integer o1, Integer o2) {
        return o2 - o1;
    }
}

class MyComparator2 implements Comparator<String>
{
    // decreasing order
    // mango banana
    // banana  -> 6 - 5 -> 1
    //(-1 , 1) work
    @Override
    public int compare(String o1, String o2) {
        return o2.length() - o1.length();
    }
}

public class _01_Sorting_on_List
{
    public static void main(String[] args) {
        // by using comparator we can sort list as custom sorting
            List<Integer> num = new ArrayList<>();
            num.add(2);
            num.add(1);
            num.add(3);

//            num.sort(null); // by default, it sorts in ascending order
            num.sort(new MyComparator1());

        System.out.println(num);


//        to sort String by length
        List<String> fruits = new ArrayList<>();
        fruits.add("Mango");
        fruits.add("Banana");
        fruits.add("pineapple");

        fruits.sort(new MyComparator2());
        System.out.println(fruits);
    }
}
