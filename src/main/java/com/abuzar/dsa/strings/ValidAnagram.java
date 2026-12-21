package com.abuzar.dsa.strings;

public class ValidAnagram {
    static boolean isAnagram(String s,String t){
        if(s.length()!=t.length())
        {
            return false;
        }
        int []count=new int[26];

        for(int i=0;i<s.length();i++)
        {
            count[s.charAt(i)-'a']++;
            count[t.charAt(i)-'a']--;
        }

        for(int c:count)
        {
            if(c!=0)
                return false;
        }
        return true;
    }
    static void main() {
        System.out.println(isAnagram("listen","silent"));
        System.out.println(isAnagram("rat","car"));
        System.out.println(isAnagram("a","ab"));

    }
}
