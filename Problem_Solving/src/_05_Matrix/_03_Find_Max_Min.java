package _05_Matrix;

import java.util.Scanner;

public class _03_Find_Max_Min
{
    public static void main(String[] args) {
        /*
        Find the max and min element in given array
         */
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the row size : ");
        int n = sc.nextInt();
        System.out.println("Enter the col size : ");
        int m = sc.nextInt();
        int arr[][] = new int[n][m];

        System.out.println("Enter the array ele : ");
        for(int i = 0;i<n;i++)
        {
            for(int j = 0;j<m;j++)
            {
                arr[i][j] = sc.nextInt();
            }
        }

        int findMax = findMax(arr);
        int findMin =findMin(arr);

        System.out.println(" min element : " + findMin + ", max Element : " + findMax);

    }

    public static int findMax(int arr[][])
    {
        int max = Integer.MIN_VALUE;
        for(int i = 0;i<arr.length;i++)
        {
            for(int j = 0;j<arr[i].length;j++)
            {
                if(arr[i][j] > max)
                {
                    max = arr[i][j];
                }
            }
        }

        return max;
    }

    public static int findMin(int arr[][])
    {
        int min = Integer.MAX_VALUE;
        for(int i = 0;i<arr.length;i++)
        {
            for(int j = 0;j<arr[i].length;j++)
            {
                if(arr[i][j] < min)
                {
                    min = arr[i][j];
                }
            }
        }

        return min;
    }
}
