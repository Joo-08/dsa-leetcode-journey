/* Sliding Window 2
Question :   Maximum Average Subarray I(643)
Description : 
You are given an integer array nums consisting of n elements, and an integer k.
Find a contiguous subarray whose length is equal to k that has the maximum average value and return this value. 
Any answer with a calculation error less than 10-5 will be accepted.
Example 1:
Input: nums = [1,12,-5,-6,50,3], k = 4
Output: 12.75000
Explanation: Maximum average is (12 - 5 - 6 + 50) / 4 = 51 / 4 = 12.75
Example 2:
Input: nums = [5], k = 1
Output: 5.00000
Difficulty : Easy
Solution :
*/
public class MaximumAvgOfSubarrayofSizeK {
    public static double findMaxAverage(int[] nums,int k){
        int n = nums.length;
        double maxAvg =  0;
        int sum=0;
        for (int i=0;i<k;i++) {
            sum+=nums[i];
        }
        maxAvg = (double)sum/k;
        double best = maxAvg;
        for (int i=k;i<n;i++) {
            sum += nums[i];
            sum -= nums[i-k];
            maxAvg = (double)sum/5;
            best = Math.max(best,maxAvg);
        }
    return best;
    }
    public static void main(String[] args) {
    
        System.out.println(MaximumAvgOfSubarrayofSizeK.findMaxAverage(new int[]{1, 12, -5, -6, 50, 3}, 4)); // 12.75
        System.out.println(MaximumAvgOfSubarrayofSizeK.findMaxAverage(new int[]{5}, 1));                    // 5.0
        System.out.println(MaximumAvgOfSubarrayofSizeK.findMaxAverage(new int[]{0, 1, 1, 3, 3}, 4));        // 2.0
        System.out.println(MaximumAvgOfSubarrayofSizeK.findMaxAverage(new int[]{-1, -2, -3, -4}, 2));       // -1.5
        System.out.println(MaximumAvgOfSubarrayofSizeK.findMaxAverage(new int[]{4, -1, 2}, 3));             // 1.6666666666666667
        System.out.println(MaximumAvgOfSubarrayofSizeK.findMaxAverage(new int[]{-5, -2, -8}, 1));           // -2.0
        System.out.println(MaximumAvgOfSubarrayofSizeK.findMaxAverage(new int[]{7, 4, 5, 8, 8, 3, 9, 8, 7, 6}, 7)); // 7.0
    }





}
