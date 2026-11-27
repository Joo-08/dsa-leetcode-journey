import java.util.HashSet;

public class LongestSubstringWithoutRepeatingCharacters {

    static class Solution {
        public int lengthOfLongestSubstring(String s) {
            int n = s.length();
            int left = 0;
            int max = 0;
            HashSet<Character> hs = new HashSet<>();
            for (int right = 0; right < n; right++) {
                while (hs.contains(s.charAt(right))) {
                    hs.remove(s.charAt(left));
                    left++;
                }
                hs.add(s.charAt(right));
                max = Math.max(max, right - left + 1);
            }
            return max;
        }
    }

    public static void main(String[] args) {
        Solution sol = new Solution();

        System.out.println(sol.lengthOfLongestSubstring("abcabcbb")); // 3
        System.out.println(sol.lengthOfLongestSubstring("bbbbb"));    // 1
        System.out.println(sol.lengthOfLongestSubstring("pwwkew"));   // 3
        System.out.println(sol.lengthOfLongestSubstring("abcb"));     // 3
        System.out.println(sol.lengthOfLongestSubstring(""));         // 0
    }
}