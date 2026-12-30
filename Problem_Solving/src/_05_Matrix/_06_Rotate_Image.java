package _05_Matrix;

class Solution {
    public void rotate(int[][] matrix) {
        /* transpose Array and swap value
        1 , 2, 3    1 , 4 , 7   7 , 4 , 1
        4 , 5, 6 => 2 , 5 , 8 => 8 , 5 ,2
        7 , 8 ,9    3 , 6 , 9   9 , 6 , 3
        */

        transPose(matrix);
        System.out.println("After Transpose");
        printMatrix(matrix);

        swapValues(matrix);
    }

    public void transPose(int[][] matrix)
    {
        int n = matrix.length;
        int m = matrix[0].length;
        for(int i = 0;i<m;i++)
        {
            for(int j = i+1;j<n;j++)
            {
                // swap the values
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }
    }

    public void swapValues(int matrix[][])
    {
        int n = matrix.length;

        for(int i = 0;i<n;i++)
        {
            int start = 0 , end = matrix[i].length -1;
            while(start < end)
            {
                int temp = matrix[i][start];
                matrix[i][start] = matrix[i][end];
                matrix[i][end] = temp;

                start++;
                end--;
            }
        }
    }

    public void printMatrix(int arr[][])
    {
        System.out.println("Printing array : ");
        for(int i = 0;i<arr.length;i++)
        {
            for(int j = 0;j<arr[0].length;j++)
            {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}

public class _06_Rotate_Image
{
    public static void main(String[] args) {
        Solution s = new Solution();

        int arr[][] = { {1 ,2 ,3},
                {4 , 5 ,6} ,
                {7 , 8 , 9}
        };

        s.rotate(arr);
        s.printMatrix(arr);

    }


}

