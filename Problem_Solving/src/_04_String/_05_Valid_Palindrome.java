package _04_String;

public class _05_Valid_Palindrome
{
    public static void main(String[] args) {
//        String s = "aa";
        String s = "A man, a plan, a canal: Panama";
        _05_Valid_Palindrome obj = new _05_Valid_Palindrome();
        System.out.println(obj.makePalindrome(s));

        System.out.println(obj.isPalindrome(s));

        String test = "madam";
        System.out.println(checkPalindrome(test));
    }

    public boolean makePalindrome(String s) {
        // Your code goes here
        StringBuffer rev = new StringBuffer();
        for(int i = s.length()-1;i>=0;i--)
        {
            rev.append(s.charAt(i));
        }

        return s.contentEquals(rev);
    }

    public boolean isPalindrome(String s) {
        StringBuffer reverse = new StringBuffer();
        for(char c : s.toCharArray())
        {
            if(Character.isLetterOrDigit(c))
            {
                reverse.append(Character.toLowerCase(c));
            }
        }

        int i = 0 , j = reverse.length()-1;

        while (i<j) {
            if (reverse.charAt(i) != reverse.charAt(j))
            {
                return false;
            }
            i++;
            j--;
        }

        return true;
    }

    public static boolean checkPalindrome(String str)
    {
        int i = 0 , j = str.length()-1;
        while (i < j)
        {
            char leftChar = str.charAt(i);
            char rightChar = str.charAt(j);

            if(leftChar != rightChar)
            {
                return false;
            }

            i++;
            j--;
        }

        return true;
    }
}
