package _09_Bitwise_Operator;

public class _04_Binary_Complement
{
    public static void main(String[] args) {
        System.out.println(~5);
        // it first it  found the bit
        // 00000101
//        ~
        // 11111010
        // Since the MSB is 1, the result is negative.
        // the ~
        // 00000101
        // add 1
        // 00000110
        // it shows 6, but it is negative
    }
}
