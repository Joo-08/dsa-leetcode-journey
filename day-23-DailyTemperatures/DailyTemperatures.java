/* Satck : 4
Question :  Daily Temperatures(739)
Description : 
Given an array of integers temperatures represents the daily temperatures, return an array answer such that answer[i] is the number of days you have to wait after the ith day to get a warmer temperature. If there is no future day for which this is possible, keep answer[i] == 0 instead.
Example 1:
Input: temperatures = [73,74,75,71,69,72,76,73]
Output: [1,1,4,2,1,1,0,0]
Example 2:
Input: temperatures = [30,40,50,60]
Output: [1,1,1,0]
Example 3:
Input: temperatures = [30,60,90]
Output: [1,1,0]
Difficulty : Medium
Solution :
*/
import java.util.Arrays;
import java.util.Stack;

class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        int res[] = new int[n];
        Stack<Integer> stack = new Stack<>();

        for(int i=n-1;i>=0;i--) {
            while (!stack.isEmpty() && temperatures[i]>temperatures[stack.peek()]) { 
                stack.pop();
            }
            if(!stack.isEmpty()) {
                res[i] = stack.peek()-i;
            }
            stack.push(i);
        }
        return res;
    }
}

public class DailyTemperatures {
    public static void main(String[] args) {
        int[][] testCases = {
            {73, 74, 75, 71, 69, 72, 76, 73},
            {30, 40, 50, 60},
            {90, 80, 70, 60},
            {50, 50, 50},
            {73, 73, 74},
            {75},
            {89, 62, 70, 58, 47, 47, 46, 76, 100, 70}
        };

        Solution solution = new Solution();
        for (int[] temperatures : testCases) {
            System.out.println("Input:  " + Arrays.toString(temperatures));
            System.out.println("Output: " + Arrays.toString(solution.dailyTemperatures(temperatures)));
            System.out.println();
        }
    }
}
