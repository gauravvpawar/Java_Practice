package _05_Matrix;

import java.util.Arrays;

public class _08_Find_Target
{
    public static void main(String[] args) {
        /*
        Find the target element present in given matrix
         */

        int arr[][] = {{1 ,2 ,3} ,
                {4 ,5 ,6},
                {7 , 8 ,9}
        };

        int target = 4;
        boolean ans1 = findTarget(arr, target);
        System.out.println(ans1);

        System.out.println(searchMatrix(arr , target));
    }

    // TC ->O(n^2)
    public static boolean findTarget(int mat[][] , int target)
    {
        for(int i = 0;i<mat.length;i++)
        {
            for(int j = 0;j<mat[0].length;j++)
            {
                if(mat[i][j] == target)
                {
                    return true;
                }
            }
        }

        return false;
    }

    // binary search
    public static boolean searchMatrix(int matrix[][] , int target)
    {
        int n = matrix.length;
        int m = matrix[0].length;

        int row = 0 , col = m-1;
        while (row < n && col >= 0)
        {
            if(matrix[row][col] == target)
            {
                return true;
            }else if(matrix[row][col] < target)
            {
                row++;
            }else{
                col = col - 1;
            }
        }

        return false;
    }
}
