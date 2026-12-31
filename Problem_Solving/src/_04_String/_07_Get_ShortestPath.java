package _04_String;

public class _07_Get_ShortestPath
{
    public static void main(String[] args) {
        // string we have the given direction according that calculate the shortest distance
        String str = "WNEENESENNN";
        System.out.println(getShortestPath(str));
    }

    public static float getShortestPath(String str)
    {
        // to find the object move in which direction
        int x = 0 , y = 0;
        for(int i = 0;i<str.length();i++)
        {
            char dir = str.charAt(i);

            if(dir == 'N')
            {
                y = y +1;
            }else if(dir == 'E')
            {
                x = x + 1;
            }else if(dir == 'W')
            {
                x = x - 1;
            }else{
                y = y -1;
            }
        }

        int X = x * x;
        int Y = y* y;

        // to find the distance of two points
        // `/(x2-x1)^2 + (y2-y2)^2

        return (float)Math.sqrt(X + Y);
    }
}
