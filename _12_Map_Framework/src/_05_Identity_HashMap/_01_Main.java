package _05_Identity_HashMap;

import java.util.HashMap;
import java.util.IdentityHashMap;

public class _01_Main
{
    public static void main(String[] args) {
        String key1 = new String("key");
        String key2 = new String("key");

        HashMap<String , Integer> hm = new HashMap<>();
        hm.put(key1 , 1);
        hm.put(key2 , 2); // because hashmap check it get index value for key and .equals through check that key already exist
            // if it is then just update key
        System.out.println(key1.equals(key2));
        System.out.println(hm);

        IdentityHashMap<String , Integer> identityHashMap = new IdentityHashMap<>();
        identityHashMap.put(key1 , 1);
        identityHashMap.put(key2 , 2);

        // it checks for == key data
        System.out.println(System.identityHashCode(key1));
        System.out.println(System.identityHashCode(key2));
        System.out.println(identityHashMap);
    }
}
