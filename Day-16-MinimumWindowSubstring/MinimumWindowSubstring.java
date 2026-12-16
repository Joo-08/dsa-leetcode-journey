/* Sliding Window 6
Question :   Minimum Window Substring(76)
Description : 
Given two strings s and t of lengths m and n respectively, return the minimum window substring of s such that every character in t (including duplicates) is included in the window. If there is no such substring, return the empty string "".
The testcases will be generated such that the answer is unique.
Example 1:
Input: s = "ADOBECODEBANC", t = "ABC"
Output: "BANC"
Explanation: The minimum window substring "BANC" includes 'A', 'B', and 'C' from string t.
Example 2:
Input: s = "a", t = "a"
Output: "a"
Explanation: The entire string s is the minimum window.
Example 3:
Input: s = "a", t = "aa"
Output: ""
Explanation: Both 'a's from t must be included in the window.
Since the largest window of s only has one 'a', return empty string.
Difficulty : Hard
Solution :
*/
class Solution {
    public String minWindow(String s, String t) {
      int[] smap = new int[256];
      int[] tmap = new int[256];
      for (char ch : t.toCharArray()) {
          tmap[ch]++;
      }
      int left = 0;
      int right = 0;
      int minLen = Integer.MAX_VALUE;
      int start = 0;
      for (; right<s.length();right++) {
        smap[s.charAt(right)]++;
        while (contains(tmap,smap)) {
            if (right-left+1 < minLen) {
                minLen = right-left+1;
                start = left;
            }
            smap[s.charAt(left++)]--;
        }  
      }
    return minLen == Integer.MAX_VALUE ? " " : s.substring(start , start+minLen);
}
    private boolean contains(int[] tmap,int[] smap){
        for (int i=0;i<smap.length;i++) {
            if (tmap[i]>smap[i]) {
                return false;
            }
        }
    return true;
    }
}
public class MinimumWindowSubstring {

    public static void main(String[] args) {
        Solution sol = new Solution();

        System.out.println(sol.minWindow("ADOBECODEBANC", "ABC")); // BANC
        System.out.println(sol.minWindow("a", "a"));               // a
        System.out.println(sol.minWindow("a", "aa"));              // (empty string)
        System.out.println(sol.minWindow("XABXC", "ABC"));         // ABXC
    }
}
