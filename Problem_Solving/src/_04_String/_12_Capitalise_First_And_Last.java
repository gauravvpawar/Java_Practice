package _04_String;

public class _12_Capitalise_First_And_Last
{
    public static void main(String[] args) {
        // capitalise first and last
        String s = "take u forward is awesome";
        System.out.println(capitalizeFirstLast(s));
    }

    public static String capitalizeFirstLast(String s) {
        // Your code goes here
        StringBuffer ans = new StringBuffer("");

        String words[] = s.split(" ");
        for(int idx = 0;idx<words.length;idx++)
        {
            String word = words[idx];
            if(word.length() < 3)
            {
                ans.append(word.toUpperCase());
                if(idx < words.length-1)
                {
                    ans.append(" ");
                }
                continue;
            }

            ans.append(Character.toUpperCase(word.charAt(0)));
            for(int i = 1;i<word.length()-1;i++)
            {
                char ch = word.charAt(i);
                ans.append(Character.toLowerCase(ch));
            }
            ans.append(Character.toUpperCase(word.charAt(word.length()-1)));
            if(idx < words.length-1)
            {
                ans.append(" ");
            }
        }

        return ans.toString();
    }
}
