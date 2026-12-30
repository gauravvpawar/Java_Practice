package _01_Arrays;

import java.util.HashMap;

public class _41_find_Single
{
    public static void main(String[] args) {
        int arr[] = {2,2,1};

        _41_find_Single obj = new _41_find_Single();
        System.out.println(obj.singleNumber(arr));;
    }

    public int singleNumber(int nums[])
    {
        HashMap<Integer , Integer> hs = new HashMap<>();
        for(int num : nums)
        {
            if(!hs.containsKey(num))
            {
                hs.put(num , 0);
            }

            hs.put(num , hs.get(num) + 1);
        }

        for(int num : nums)
        {
            if(hs.get(num) == 1)
            {
                return num;
            }
        }
        return -1;
    }

}
