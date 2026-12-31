package _04_String;

public class _09_LargestString
{
    public static void main(String[] args) {
        String fruits[] = { "apple" , "mango" , "banana"};

        // compare to
        // return 0 when both str1 and str2 are equal
        // return 1 when Str1 is greater that str2
        // return -1 when Str2 is greater than str1

        String largest = fruits[0];
        for(int i = 1;i<fruits.length;i++)
        {
            if(largest.compareTo(fruits[i]) < 0)
            {
                largest = fruits[i];
            }
        }

        System.out.println("Largest : " + largest);
    }
}
