package _09_Bitwise_Operator;

public class _07_Bits_Operation
{
    public static void main(String[] args) {
        // find the ith idx value of num
        // 1010 i = 2
        //  1
        // it return o
        System.out.println(getIth(10 , 2));

        System.out.println(setIth(10 , 2));

    }

    public static int getIth(int num , int idx)
    {
        int place = 1 <<idx;
        if((num & place) == 0)
        {
            return 0;
        }else{
            return 1;
        }
    }

    public static int setIth(int num , int idx)
    {
        // 1010
        // 0100
        // 1110 => 14
        int bitmax = 1 << idx;
        return num | bitmax;
    }

    public static int updateIth(int num , int idx)
    {
        // 10
        // 1010 = 10 it have to be 8 idx 2
        // ~(0010)
        // 1101

        //1010
        //1101 &
        //1000 => 8
        int bitMax = 1 << idx;
        return num & bitMax;
    }
}
