package _04_String;

public class _13_String_Compression
{
    public static void main(String[] args) {
        String s = "aaabbc";

        System.out.println(compression(s));
    }

    public static String compression(String s)
    {
        String ans = "";
        int count = 1;
        for(int i = 1;i<s.length();i++)
        {
            if(s.charAt(i) == s.charAt(i-1))
            {
                count = count + 1;
            }else{
                ans = ans + s.charAt(i-1)+count;
                count = 1;
            }
        }

        return ans;
    }
}
