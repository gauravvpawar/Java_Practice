package _01_Arrays;

import java.util.*;

public class _11_Revers_Array
{
    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter the array size : ");
//        int n = sc.nextInt();
//
//        int arr[] = new int[n];
//        System.out.println("Enter the array element : ");
//        for (int i = 0;i<n;i++)
//        {
//            arr[i] = sc.nextInt();
//        }

        int a = 10 ;
        int b =  20;
        swap(a, b);
        System.out.println(a);
        System.out.println(b);

        // to swap the array
        int arr[] = {1 , 2 , 3 ,4 ,5};
        System.out.println("Before Swap");
        System.out.println(Arrays.toString(arr));

        swapArray(arr);
        System.out.println("After Swap : ");
        System.out.println(Arrays.toString(arr));
    }

    public static void swap(int a , int b)
    {
        int temp = a;
        a = b;
        b = temp;
    }

    public static void swapArray(int arr[])
    {
        int n = arr.length;

        int start = 0 , end = n-1;
        while (start < end)
        {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;

            start++;
            end--;
        }
    }
}
