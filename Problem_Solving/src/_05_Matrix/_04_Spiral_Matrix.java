package _05_Matrix;

public class _04_Spiral_Matrix
{
    public static void main(String[] args) {
        // print the array in spiral matrix
        /*
        int arr[][] = {{1 , 2 ,3}  ,

                {4 , 5 ,6} ,
                {7, 8 , 9}};

        */

        // print the array in spiral matrix
        //1 , 2 ,3 , 6 , 9 , 8 , 7 , 4 , 5

        int arr[][] = { {1 , 2 ,3 ,4} ,
                        {5 , 6 , 7 , 8} ,
                    {9 , 10 , 11 ,12}};

        // output -> 1 2 3 4 8 12 11 10 9 5 6 7
        printSpiral(arr);
    }

    public static void printSpiral(int arr[][])
    {
        int n = arr.length;
        int m = arr[0].length;

        int startRow = 0, startCol = 0 , endCol = m - 1, endRow = n - 1;

        while (startRow <= endRow && startCol <= endCol)
        {
            // first print array from start
            for(int i = startCol;i<=endCol;i++)
            {
                System.out.print(arr[startRow][i] +" ");
            }

            // print the array right Col
            for(int i = startRow+1;i<=endRow;i++)
            {
                System.out.print(arr[i][endCol] + " ");
            }

            // print the bottom
            if(startRow < endRow) {
                for (int i = endCol - 1; i >= startCol; i--) {
                    System.out.print(arr[endRow][i] + " ");
                }
            }

            // print the array from bottom to top
            if(startCol < endCol) {
                for (int i = endRow - 1; i > startRow; i--) {
                    System.out.print(arr[i][startCol] + " ");
                }
            }

            startRow++;
            endRow--;
            startCol++;
            endCol--;
        }
    }
}
