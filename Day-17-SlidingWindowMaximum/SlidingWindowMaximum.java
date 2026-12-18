/* Sliding Window 7
Question :   Sliding Window Maximum(239)
Description : 
You are given an array of integers nums, there is a sliding window of size k which is moving from the very left of the array to the very right. You can only see the k numbers in the window. Each time the sliding window moves right by one position.
Return the max sliding window.
Example 1:
Input: nums = [1,3,-1,-3,5,3,6,7], k = 3
Output: [3,3,5,5,6,7]
Explanation: 
Window position                Max
---------------               -----
[1  3  -1] -3  5  3  6  7       3
 1 [3  -1  -3] 5  3  6  7       3
 1  3 [-1  -3  5] 3  6  7       5
 1  3  -1 [-3  5  3] 6  7       5
 1  3  -1  -3 [5  3  6] 7       6
 1  3  -1  -3  5 [3  6  7]      7
Example 2:
Input: nums = [1], k = 1
Output: [1]
Difficulty : Hard
Solution :
*/
import java.util.*;
class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
       int n = nums.length;

       //initialize the deque
       Deque<Integer> deque = new ArrayDeque<>();
       int[] result = new int[n-k+1];

       //process the first sliding window 
        for(int i=0;i<k;i++){
            while (!deque.isEmpty() && nums[deque.peekLast()] <= nums[i]) { 
                deque.pollLast();
            }
            deque.offerLast(i);
        }

        //add the first element in to the result 
        result[0] = nums[deque.peekFirst()];

        //process the remaining elements
        for (int i=k;i<n;i++) {
            //remove the first if present
            if (deque.peekFirst() <= i-k) {
                deque.pollFirst();
            }

            //process the remaining elements
            while (!deque.isEmpty() && nums[deque.peekLast()] <= nums[i]) { 
                deque.pollLast();
            }
            deque.offerLast(i);


            result[i-k+1] = nums[deque.peekFirst()];



        }

    return result;

    }
}

public class SlidingWindowMaximum {
    public static void main(String[] args) {
        Solution solution = new Solution();

        int[] nums1 = {1, 3, -1, -3, 5, 3, 6, 7};
        int k1 = 3;
        System.out.println("Test 1: " + Arrays.toString(solution.maxSlidingWindow(nums1, k1)));

        int[] nums2 = {1};
        int k2 = 1;
        System.out.println("Test 2: " + Arrays.toString(solution.maxSlidingWindow(nums2, k2)));

        int[] nums3 = {9, 11};
        int k3 = 2;
        System.out.println("Test 3: " + Arrays.toString(solution.maxSlidingWindow(nums3, k3)));

        int[] nums4 = {5, 4, 3, 2, 1};
        int k4 = 2;
        System.out.println("Test 4: " + Arrays.toString(solution.maxSlidingWindow(nums4, k4)));
    }
}

