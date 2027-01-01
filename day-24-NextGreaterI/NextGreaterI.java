/* Satck : 5
Question :  Next Greater Element I(496)
Description : 
The next greater element of some element x in an array is the first greater element that is to the right of x in the same array.
You are given two distinct 0-indexed integer arrays nums1 and nums2, where nums1 is a subset of nums2.
For each 0 <= i < nums1.length, find the index j such that nums1[i] == nums2[j] and determine the next greater element of nums2[j] in nums2. If there is no next greater element, then the answer for this query is -1.
Return an array ans of length nums1.length such that ans[i] is the next greater element as described above.
Example 1:
Input: nums1 = [4,1,2], nums2 = [1,3,4,2]
Output: [-1,3,-1]
Explanation: The next greater element for each value of nums1 is as follows:
- 4 is underlined in nums2 = [1,3,4,2]. There is no next greater element, so the answer is -1.
- 1 is underlined in nums2 = [1,3,4,2]. The next greater element is 3.
- 2 is underlined in nums2 = [1,3,4,2]. There is no next greater element, so the answer is -1.
Example 2:
Input: nums1 = [2,4], nums2 = [1,2,3,4]
Output: [3,-1]
Explanation: The next greater element for each value of nums1 is as follows:
- 2 is underlined in nums2 = [1,2,3,4]. The next greater element is 3.
- 4 is underlined in nums2 = [1,2,3,4]. There is no next greater element, so the answer is -1.
Difficulty : Easy
Solution : Method 1
*/
import java.util.Arrays;
//Method 1 : Array Implementation of stack 
class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int n1 = nums1.length;
        int n2 = nums2.length;
        int res[] = new int[n2];
        int stack[] = new int[n2];
        int nxt[] = new int[n1];
        int top=-1;

        for (int i=n2-1;i>=0;i--) {
            int num = nums2[i];
            if (top==-1) {
                stack[++top] = num;
            }
            if (stack[top]>num) {
                res[i] = stack[top];
                stack[++top] = num;
            }
            while (top>=0 && stack[top]<=num) { 
                top--;
            }
            if (top==-1) {
                res[i]=-1;
            }
            else{
                res[i]=stack[top];
            }

            stack[++top] = num;
        }

        for (int i=0;i<n1;i++) {
            for (int j=0;j<n2;j++) {
                if (nums1[i]==nums2[j]) {
                    nxt[i] = res[j];
                }
            }
        }
    return nxt;
    }
}
public class NextGreaterI {
    static void runTest(int[] nums1, int[] nums2) {
        int[] result = new Solution().nextGreaterElement(nums1, nums2);
        System.out.println(Arrays.toString(result));
    }

    public static void main(String[] args) {
        runTest(new int[]{4, 1, 2}, new int[]{1, 3, 4, 2}); //[-1, 3, -1]
        runTest(new int[]{2, 4}, new int[]{1, 2, 3, 4}); //[3, -1]
        runTest(new int[]{1}, new int[]{1}); //[-1]
        runTest(new int[]{5, 4, 3}, new int[]{5, 4, 3, 2, 1}); //[-1, -1, -1]
        runTest(new int[]{1, 2, 3}, new int[]{1, 2, 3, 4, 5}); //[2, 3, 4]
        runTest(new int[]{2, 1, 5}, new int[]{2, 1, 5, 3, 4}); //[5, 5, -1]
        runTest(new int[]{0, 7}, new int[]{7, 0, 10000}); //[10000, 10000]
    }
}





