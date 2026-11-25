/* Two Pointers : 10
Question :   Longest Palindromic Substring (5)
Description : 
Given a string s, return the longest palindromic substring in s.
Example 1:
Input: s = "babad"
Output: "bab"
Explanation: "aba" is also a valid answer.
Example 2:
Input: s = "cbbd"
Output: "bb"
Difficulty : Medium
Solution :

*/
import java.util.Scanner;
class Solution {
    int start = 0;
    int maxLen = 1;

    public String longestPalindrome(String s){
        int n = s.length();
        for (int i =0 ;i<n;i++) {
            expand(s,i,i);
            expand(s,i,i+1);
        }
        return s.substring(start,start+maxLen);
    }
    public void expand(String s , int i, int j){
        int m = s.length();
        while (i>=0 && j<m) { 
            if (s.charAt(i) != s.charAt(j)) {
                break;
            }
        i--;
        j++;
        }
        int len = j-i-1;
        if (len>maxLen) {
            maxLen = len;
            start = i+1;
        }
    }

}

public class LongestPalindromicSubstring {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String s = sc.nextLine();

        Solution sol = new Solution();
        System.out.println("Longest palindromic substring: " + sol.longestPalindrome(s));

        sc.close();
    }
}