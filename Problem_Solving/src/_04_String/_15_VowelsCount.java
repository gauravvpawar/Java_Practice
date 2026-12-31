package _04_String;

public class _15_VowelsCount
{
    public static void main(String[] args) {
        // count the number of vowels occur in String
        String s = "pune";
        System.out.println(countVowels(s));
    }

    public static int countVowels(String s)
    {
        int count = 0;
        s = s.toLowerCase();

        for(int i = 0;i<s.length();i++)
        {
            if( (s.charAt(i) == 'a') ||
                    s.charAt(i) == 'e' ||
                    s.charAt(i) == 'i'||
                    s.charAt(i) == 'o'||
                    s.charAt(i) == 'u')
            {
                count = count + 1;
            }
        }

        return count;
    }
}
