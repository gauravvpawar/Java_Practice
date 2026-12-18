package _03_SortedMap_and_NavigableMap;


import java.util.NavigableMap;
import java.util.SortedMap;
import java.util.TreeMap;

public class Main
{
    public static void main(String[] args) {
        SortedMap<String , Integer> sortedMap = new TreeMap<>();
        sortedMap.put("Manav" , 50);
        sortedMap.put("Harsh" , 60);
        sortedMap.put("Nitin" , 80);

        System.out.println(sortedMap);
        System.out.println(sortedMap.firstKey());
        System.out.println(sortedMap.lastKey()); // to get first and last key using sorted map

        NavigableMap<Integer , String> navigableMap = new TreeMap<>();
        navigableMap.put(1 , "adarsh");
        navigableMap.put(3 , "arijit");
        navigableMap.put(5 , "vishal");

        System.out.println(navigableMap);
        System.out.println(navigableMap.ceilingEntry(4));
        System.out.println(navigableMap.floorEntry(2)); // to get flooring key and ceiling key from map
    }
}
