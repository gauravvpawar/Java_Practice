package _04_String;

public class _08_SubString_method
{
    public static void main(String[] args) {
//        string substring method is used to return subpart of String
        String str = "Hello World";
        System.out.println(customSubstring(str , 0 , 4));

        // it same works perform by String subString method
        System.out.println(str.substring(0 , 4));
    }

    public static String customSubstring(String str , int startIdx , int endIdx)
    {
        String ans = "";
        for(int i = startIdx;i<endIdx;i++)
        {
            ans += str.charAt(i);
        }
        return ans;
    }
}
