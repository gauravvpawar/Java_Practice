package _05_Matrix;

public class _09_Row_Col_Sorted_Find
{
    public static void main(String[] args) {
        int[][] matrix = new int[][]{{1, 4, 7, 11, 15},
                                    {2, 5, 8, 12, 19},
                                    {3, 6, 9, 16, 22},
                                    {10, 13, 14, 17, 24},
                                    {18, 21, 23, 26, 30}};
        int target = 50;

        System.out.println(searchMatrixI(matrix , target));

        System.out.println(searchMatrixII(matrix , target));
    }

    public static boolean searchMatrixI(int[][] matrix, int target) {
        int n = matrix.length;
        int m = matrix[0].length;

        int row = 0, col = m - 1;
        while(row < n  && col >= 0)
        {
            if(matrix[row][col] == target)
            {
                return true;
            }else if(matrix[row][col] > target)
            {
                col = col - 1;
            }else{
                row = row + 1;
            }
        }

        return false;
    }

    public static boolean searchMatrixII(int matrix[][] , int target)
    {
        int n = matrix.length;
        int m = matrix[0].length;

        int col = 0, row = n-1;
        while (row >= 0 && col < m)
        {
            if(matrix[row][col] == target)
            {
                return true;
            }else if(matrix[row][col] > target)
            {
                row = row - 1;
            }else {
                col = col + 1;
            }
        }

        return false;
    }
}
