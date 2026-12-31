package _04_String;

public class _14_String_Compression
{
    public static void main(String[] args) {
        //s = abcd
        // output = abcd;

        String s = "abcd";
        System.out.println(stringCompression(s));
    }

    public static String stringCompression(String s)
    {
        String ans = "";

        for(int i = 0;i<s.length();i++)
        {
            int count = 1;
            while (i < s.length()-1 && s.charAt(i) == s.charAt(i+1))
            {
                count = count + 1;
                i++;
            }

            ans = ans + s.charAt(i);
            if(count > 1)
            {
                ans = ans + count;
            }
        }
        return ans;
    }
}
