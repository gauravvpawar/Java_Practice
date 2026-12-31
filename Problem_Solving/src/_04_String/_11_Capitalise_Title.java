package _04_String;

public class _11_Capitalise_Title
{
    public static void main(String[] args) {
        String title = "capiTalIze tHe titLe";
        // if the word length is less than 1 or 2 keep letter lower case

        System.out.println(capitalizeTitle(title));
    }

    public static String capitalizeTitle(String title) {
        String words[] = title.split(" ");
        StringBuffer ans = new StringBuffer("");

        for(int idx = 0;idx<words.length;idx++)
        {
            String word = words[idx];
            if(word.length() < 3)
            {
                ans.append(word.toLowerCase());
                continue;
            }

            ans.append(Character.toUpperCase(word.charAt(0)));
            for(int i = 1;i<word.length();i++)
            {
                char ch = word.charAt(i);
                ans.append(Character.toLowerCase(ch));
            }
            // add till last
            if(idx < words.length-1)
            {
                ans.append(" ");
            }
        }
        return ans.toString();
    }
}
