/* Problem Statement

You are given an integer array arr of size n.
Your task is to find the element that occurs most frequently in the array.

If only one element has the highest frequency, return that element.

If multiple elements have the same highest frequency, return the largest element among them.

Time Complexity

O(n)

One traversal to count frequencies

One traversal to find the required element

Space Complexity

O(n)

Extra space used to store frequencies of elements using a HashMap */

import java.util.*;

public class Max_Freq_in_Array {

    public static void main(String[] args)
    {
        int[] arr = {2, 4, 5, 2, 3, 5, 5, 4, 4, 4};

        Map<Integer,Integer> freq_map = new HashMap<>();

        for(int num : arr)
        {
            freq_map.put(num,freq_map.getOrDefault(num,0) + 1);
        }

        int max_num = Integer.MIN_VALUE;
        int max_freq = 0;

        for(Map.Entry<Integer,Integer> e: freq_map.entrySet())
        {
            int n = e.getKey();
            int freq = e.getValue();

            if(freq > max_freq || (freq == max_freq && n > max_num))
            {
                max_num = n;
                max_freq = freq;
            }
        }
        System.out.println("The number with max frequency is: " + max_num + " with frequency: " + max_freq);
    }
}
