package _04_String;

public class _04_Reverse_word_In_String
{
    public static void main(String[] args) {
        _04_Reverse_word_In_String obj = new _04_Reverse_word_In_String();
        String s = "  hello world  ";
        System.out.println(obj.reverseWords(s));;
    }

    public String reverseWords(String s) {
        String words[] = s.split(" ");
        int n = words.length;
        StringBuffer ans = new StringBuffer();
        for(int i =n-1;i>=0;i--)
        {
            ans.append(words[i]);
            if(i > 0)
            {
                ans.append(" ");
            }
        }

        return ans.toString();
    }
}
