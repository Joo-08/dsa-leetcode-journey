/* Sliding Window 10
Question :    Longest Repeating Character Replacement(424)
Description : 
You are given a string s and an integer k. You can choose any character of the string and change it to any other uppercase English character. You can perform this operation at most k times.
Return the length of the longest substring containing the same letter you can get after performing the above operations.
Example 1:
Input: s = "ABAB", k = 2
Output: 4
Explanation: Replace the two 'A's with two 'B's or vice versa.
Example 2:
Input: s = "AABABBA", k = 1
Output: 4
Explanation: Replace the one 'A' in the middle with 'B' and form "AABBBBA".
The substring "BBBB" has the longest repeating letters, which is 4.
There may exists other ways to achieve this answer too.
Difficulty : Medium
Solution :
*/
public class LongestRepeatingCharacterReplacement {
    public static void main(String[] args) {
        Solution solution = new Solution();

        System.out.println(solution.characterReplacement("ABAB", 2));     // 4
        System.out.println(solution.characterReplacement("AABABBA", 1));  // 4
        System.out.println(solution.characterReplacement("ABBB", 0));     // 3
        System.out.println(solution.characterReplacement("ABCDE", 1));    // 2
    }
}

class Solution {
    public int characterReplacement(String s, int k) {
        int[] freq = new int[26];
        int left =0;
        int right = 0;
        int maxFreq =0;
        int maxLength = 0;
        for(;right<s.length();right++){
            //counting the freq
            freq[s.charAt(right)-'A']++;

            //calculate the maxFreq
            maxFreq = Math.max(maxFreq, freq[s.charAt(right)-'A']);

            //windowsize
            int window = right-left+1;
            
            //check the validitity
            if (window-maxFreq > k) {
                freq[s.charAt(left)-'A']--;
                left++;
            }

            //else valid means update maxLEngth
            else{
                maxLength = Math.max(maxLength,right-left+1);
            }

        }
    return maxLength;
    }
}
 
