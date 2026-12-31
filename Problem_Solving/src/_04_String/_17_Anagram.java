package _04_String;

import java.util.Arrays;
import java.util.Collections;

public class _17_Anagram
{
    public static void main(String[] args) {
        String s1 = "silent";
        String s2 = "listen";

        boolean ans1 = checkAnagramI(s1,s2);

        if(ans1)
        {
            System.out.println("Given String is anagram");
        }else{
            System.out.println("Given string is not anagram");
        }

        if (checkAnagramII(s1, s2)) {
            System.out.println("Given string is angram");
        } else {
            System.out.println("given string is not anagram");
        }
    }

    public static boolean checkAnagramI(String s1 ,  String s2) {
        if (s1.length() != s2.length()) {
            return false;
        }

        s1 = s1.toLowerCase();
        s2 = s2.toLowerCase();

        if (s1.length() == s2.length())
        {
            char charArray1[] = s1.toCharArray();
            char charArray2[] = s1.toCharArray();

            Arrays.sort(charArray1);
            Arrays.sort(charArray2);

            return Arrays.equals(charArray1 , charArray2);
        }

        return false;
    }

    public static boolean checkAnagramII(String s1 , String s2)
    {
        if(s1.length() != s2.length())
        {
            return false;
        }

        int freq[] = new int[26];
        for(int i = 0;i<s1.length();i++)
        {
            freq[s1.charAt(i) - 'a']++;
            freq[s2.charAt(i) - 'a']--;
        }

        for(int ele : freq)
        {
            if(ele > 0)
            {
                return false;
            }
        }

        return true;
    }
}
