/* Sliding Window 12
Question :  Count Subarrays With Fixed Bounds(2444)
Description : 
You are given an integer array nums and two integers minK and maxK.
A fixed-bound subarray of nums is a subarray that satisfies the following conditions:
The minimum value in the subarray is equal to minK.
The maximum value in the subarray is equal to maxK.
Return the number of fixed-bound subarrays.
A subarray is a contiguous part of an array.
Example 1:
Input: nums = [1,3,5,2,7,5], minK = 1, maxK = 5
Output: 2
Explanation: The fixed-bound subarrays are [1,3,5] and [1,3,5,2].
Example 2:
Input: nums = [1,1,1,1], minK = 1, maxK = 1
Output: 10
Explanation: Every subarray of nums is a fixed-bound subarray. There are 10 possible subarrays.
Difficulty : Hard
Solution :
*/
import java.util.Arrays;

public class CountSubarraysWithFixedBounds {

    public static long countSubarrays(int[] nums, int mink, int maxk) {
        long validsubarrays = 0;
        int minkidx = -1;
        int maxkidx = -1;
        int invalididx = -1;

        for (int i=0;i<nums.length;i++) {
            if (nums[i]<mink || nums[i]>maxk) {
                invalididx = i;
            }
            if (nums[i] == mink) {
                minkidx = i;
            }
            if (nums[i] == maxk) {
                maxkidx = i;
            }

            int count = Math.max(0, Math.min(minkidx,maxkidx)-invalididx);

            validsubarrays+=count;

        }
    return validsubarrays;

    }

    public static void main(String[] args) {
        System.out.println(countSubarrays(new int[]{1, 3, 5, 2, 7, 5}, 1, 5)); // 2
        System.out.println(countSubarrays(new int[]{1, 1, 1, 1}, 1, 1));       // 10
        System.out.println(countSubarrays(new int[]{1, 2, 3}, 4, 5));          // 0
        System.out.println(countSubarrays(new int[]{5}, 5, 5));                // 1
        System.out.println(countSubarrays(new int[]{1, 5}, 1, 5));             // 1
        System.out.println(countSubarrays(new int[]{5, 2, 1}, 1, 5));          // 1
        System.out.println(countSubarrays(new int[]{1, 5, 1, 5}, 1, 5));       // 6
        System.out.println(countSubarrays(new int[]{1, 7, 5}, 1, 5));          // 0
        System.out.println(countSubarrays(new int[]{3, 1, 5, 3}, 1, 5));       // 4

        int[] large = new int[100000];
        Arrays.fill(large, 1);
        System.out.println(countSubarrays(large, 1, 1));                       // 5000050000
    }
}

