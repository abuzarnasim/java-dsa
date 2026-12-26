package com.abuzar.dsa.arrays;
import java.util.*;
public class ContainsDuplicate {

    // TC O(n*n) SC O(1)
    static boolean bruteforceContainsDuplicate(int []nums)
    {
        for(int i=0;i<nums.length-1;i++)
        {
            for(int j=i+1;j<nums.length;j++)
            {
                if(nums[i]==nums[j])
                {
                    return true;
                }
            }
        }
        return false;
    }

    // TC O(n*log(n)) SC O(1)
    static boolean sortingContainsDuplicate(int []nums)
    {
       Arrays.sort(nums);
       for(int i=1;i<nums.length;i++)
       {
           if(nums[i]==nums[i-1])
           {
               return true;
           }
       }
        return false;
    }

    // TC O(n) SC O(n)
    static boolean setContainsDuplicate(int []nums)
    {
        Set<Integer> s=new HashSet<>();

        for(int n:nums)
        {
            if(s.contains(n)){
                return true;
            }
            s.add(n);
        }

        return false;
    }

    static void main() {
        System.out.println(setContainsDuplicate(new int[]{1,2,3,4,1}));
        System.out.println(setContainsDuplicate(new int[]{1,2,3,4}));
        System.out.println(bruteforceContainsDuplicate(new int[]{1,1,1}));
        System.out.println(sortingContainsDuplicate(new int[]{1}));
        System.out.println(setContainsDuplicate(new int[]{}));
    }
}
