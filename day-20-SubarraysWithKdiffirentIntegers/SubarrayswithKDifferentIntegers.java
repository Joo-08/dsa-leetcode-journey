/* Sliding Window 11
Question :   Subarrays with K Different Integers(992)
Description : 
Given an integer array nums and an integer k, return the number of good subarrays of nums.
A good array is an array where the number of different integers in that array is exactly k.
For example, [1,2,3,1,2] has 3 different integers: 1, 2, and 3.
A subarray is a contiguous part of an array.
Example 1:
Input: nums = [1,2,1,2,3], k = 2
Output: 7
Explanation: Subarrays formed with exactly 2 different integers: [1,2], [2,1], [1,2], [2,3], [1,2,1], [2,1,2], [1,2,1,2]
Example 2:
Input: nums = [1,2,1,3,4], k = 3
Output: 3
Explanation: Subarrays formed with exactly 3 different integers: [1,2,1,3], [2,1,3], [1,3,4].
Difficulty : Hard
Solution :
*/
import java.util.HashMap;
import java.util.Map;

class Solution {
    public int subarraysWithKDistinct(int[] nums, int k) {
        return atMost(nums,k) - atMost(nums,k-1);
    }
     
    private int atMost(int[] nums , int k){
        //create the hashmap
        Map<Integer,Integer> map = new HashMap<>();
        int left = 0;
        int right = 0;
        int count = 0;
        int n = nums.length;

        //loop through the array
        for (;right<n ; right++) {
            //put the right element in the map
            map.put(nums[right] , map.getOrDefault(nums[right],0)+1);

            //check whether size is equal to the distinct elements in the hashmap
            while (map.size() > k) {
                //remove the left element 
                map.put(nums[left] , map.get(nums[left])-1);

                //check whether the particular element ran out to 0
                if (map.get(nums[left])==0) {
                    map.remove(nums[left]); // if so remove the entire element like it should not exist in the map and affect the counting
                }
                left = left+1; //move the left pointer
            }

                count += right-left+1;
                
            }
        return count;

        }
}

public class SubarrayswithKDifferentIntegers {
    public static void main(String[] args) {
        Solution solution = new Solution();

        int[] nums1 = {1, 2, 1, 2, 3};
        int k1 = 2;
        System.out.println("Output: " + solution.subarraysWithKDistinct(nums1, k1)); // 7

        int[] nums2 = {1, 2, 1, 3, 4};
        int k2 = 3;
        System.out.println("Output: " + solution.subarraysWithKDistinct(nums2, k2)); // 3

        int[] nums3 = {1, 1, 1, 1};
        int k3 = 1;
        System.out.println("Output: " + solution.subarraysWithKDistinct(nums3, k3)); // 10

        int[] nums4 = {1, 2, 3, 4, 5};
        int k4 = 1;
        System.out.println("Output: " + solution.subarraysWithKDistinct(nums4, k4)); // 5

        int[] nums5 = {1, 2, 1, 2, 1};
        int k5 = 2;
        System.out.println("Output: " + solution.subarraysWithKDistinct(nums5, k5)); // 10

        int[] nums6 = {1, 2, 3};
        int k6 = 2;
        System.out.println("Output: " + solution.subarraysWithKDistinct(nums6, k6)); // 2

        int[] nums7 = {1, 1, 2};
        int k7 = 3;
        System.out.println("Output: " + solution.subarraysWithKDistinct(nums7, k7)); // 0

        int[] nums8 = {2, 2, 1, 2, 2};
        int k8 = 2;
        System.out.println("Output: " + solution.subarraysWithKDistinct(nums8, k8)); // 8

        int[] nums9 = {1, 2, 1, 3, 4, 2, 3};
        int k9 = 3;
        System.out.println("Output: " + solution.subarraysWithKDistinct(nums9, k9)); // 6
    }
}

