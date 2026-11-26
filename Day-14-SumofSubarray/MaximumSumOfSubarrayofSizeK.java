/* Sliding Window 1
Question :   Maximum Sum Subarray of size K
Difficulty : Easy
Solution :
*/
class MaximumSumOfSubarrayofSizeK{
    static  int maxSum(int nums[],int k){
        int n = nums.length;
        int maxSum=0;
        for (int i=0;i<k;i++) {
            maxSum+=nums[i];
        }
        int best = maxSum;
        for (int i=k;i<n;i++) {
            maxSum += nums[i];
            maxSum -= nums[i-k];
            best = Math.max(best, maxSum);
        }
    return best;
    } 
    public static void main(String[] args) {
        System.out.println(maxSum(new int[]{2, 1, 5, 1, 3, 2}, 3));   // 9
        System.out.println(maxSum(new int[]{2, 3, 4, 1, 5}, 2));      // 7
        System.out.println(maxSum(new int[]{-1, -2, -3, -4}, 2));     // -3
        System.out.println(maxSum(new int[]{5}, 1));                  // 5
        System.out.println(maxSum(new int[]{4, -1, 2}, 3));           // 5
        System.out.println(maxSum(new int[]{1, 4, 2, 10, 2, 3, 1, 0, 20}, 4)); // 24
        System.out.println(maxSum(new int[]{10, 1, 1, 1}, 2));        // 11
        System.out.println(maxSum(new int[]{-5, -2, -8}, 1));         // -2
    }   
}