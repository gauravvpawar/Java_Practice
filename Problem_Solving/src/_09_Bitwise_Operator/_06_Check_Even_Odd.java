package _09_Bitwise_Operator;

public class _06_Check_Even_Odd
{
    public static void main(String[] args) {
        // check the given number even or odd
        //101
        //  1
        // ____
        // 001
        int num = 5;
        checkEvenOdd(num);
    }

    public static void checkEvenOdd(int num)
    {
        int checkNum = 1;
        if((num & checkNum) == 0)
        {
            System.out.println("Given number is even");
        }else{
            System.out.println("Given number is odd");
        }
    }
}
