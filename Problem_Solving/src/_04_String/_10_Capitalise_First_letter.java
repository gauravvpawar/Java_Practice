package _04_String;

public class _10_Capitalise_First_letter
{
    public static void main(String[] args) {
        String str = "hello wORLD";

        System.out.println(toCapitalise(str));
    }

    public static String toCapitalise(String str)
    {
        StringBuilder ans = new StringBuilder("");
        char ch = Character.toUpperCase(str.charAt(0));
        ans.append(ch);

        for(int i = 1;i<str.length();i++)
        {
            if(str.charAt(i) == ' ' && i < str.length()-1)
            {
                ans.append(str.charAt(i));
                i++;
                ans.append(Character.toUpperCase(str.charAt(i)));
            }else{
                ans.append(str.charAt(i));
            }
        }

        return ans.toString();
    }
}
