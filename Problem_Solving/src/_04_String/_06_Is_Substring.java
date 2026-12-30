package _04_String;

public class _06_Is_Substring
{
    public static void main(String[] args) {
        String  s = "abc", t = "ahbgdc";
        _06_Is_Substring obj = new _06_Is_Substring();
        System.out.println(obj.isSubsequence(s , t));
    }

    public boolean isSubsequence(String s, String t) {
        int sp = 0 , tp = 0;

        while (sp < s.length() && tp < t.length())
        {
            if(s.charAt(sp) == t.charAt(tp))
            {
                sp++;
            }
            tp++;
        }

        return sp == s.length();
    }
}
