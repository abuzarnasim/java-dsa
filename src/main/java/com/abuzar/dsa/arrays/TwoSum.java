package com.abuzar.dsa.arrays;

import java.util.*;

public class TwoSum {

    // Time O(n*n) Space O(1)
    public static int[] bruteForce(int []nums,int target){
        for(int i=0;i<nums.length;i++)
        {
            for(int j=i+1;j<nums.length;j++)
            {
                if(nums[i]+nums[j]==target)
                {
                    return new int[]{i,j};
                }
            }
        }
        return new int[]{};
    }

    // Time O(n) Space O(n)
    public static int[] hashMap(int []nums,int target){
        Map<Integer,Integer> seen=new HashMap<>();

        for(int i=0;i<nums.length;i++)
        {
            int complement=target-nums[i];
            if(seen.containsKey(complement))
            {
                return new int[]{seen.get(complement),i};
            }
            seen.put(nums[i],i);
        }
        return new int[]{};
    }

     static void main() {
        int []result=bruteForce(new int[]{2, 7, 11, 15},9);
        System.out.println(result[0]+" "+result[1]);

        System.out.println(Arrays.toString(hashMap(new int[]{2, 7, 11, 15},9)));
        System.out.println(Arrays.toString(hashMap(new int[]{3,2,4},6)));
        System.out.println(Arrays.toString(hashMap(new int[]{3,3},6)));
    }
}
