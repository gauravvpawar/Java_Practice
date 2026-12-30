package _05_Matrix;

public class _07_Diagonal_Sum
{
    public static void main(String[] args) {
        int arr[][]= { {1 , 2 , 3} ,
                {4 , 5 ,6},
                {7 ,8 ,9}
        };

        int sum1 = diagonalSumI(arr);
        int sum2 = diagonalSumII(arr);

        System.out.println(sum1);
        System.out.println(sum2);
    }
    public static int diagonalSumI(int[][] mat) {
        // TC -> O(n^2)
        int sum = 0;
        for(int i = 0;i<mat.length;i++)
        {
            for(int j = 0;j<mat.length;j++)
            {
                if(i == j || i + j == mat.length -1)
                {
                    sum = sum + mat[i][j];
                }
            }
        }

        return sum;
    }

    public static int diagonalSumII(int mat[][])
    {
        int sum = 0;
        for(int i = 0;i<mat.length;i++)
        {
            sum = sum + mat[i][i];

            // do not have to add i == j for repeat
            // i + j == mat.length -1
            // j = mat.length-i - 1;
            if( i != mat.length - i -1)
            {
                sum = sum + mat[i][mat.length - i - 1];
            }
        }

        return sum;
    }
}
