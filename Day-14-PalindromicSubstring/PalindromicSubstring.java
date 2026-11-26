/* Two Pointers : 11
Question :   Palindromic Substrings (647)
Description : 
Given a string s, return the number of palindromic substrings in it.
A string is a palindrome when it reads the same backward as forward.
A substring is a contiguous sequence of characters within the string.
Example 1:
Input: s = "abc"
Output: 3
Explanation: Three palindromic strings: "a", "b", "c".
Example 2:
Input: s = "aaa"
Output: 6
Explanation: Six palindromic strings: "a", "a", "a", "aa", "aa", "aaa".
Difficulty : Medium
Solution :

*/
import java.util.Scanner;
class Solution {
    int count=0;
    public int countSubstrings(String s) {
        int n = s.length();
        for(int i=0;i<n;i++){
            expand(s,i,i);
            expand(s,i,i+1);
        }
        return count;
    }
    public void expand(String s ,int i , int j){
        int m = s.length();
        while (i>=0 && j<m) { 
            if (s.charAt(i)!=s.charAt(j)) {
                break;
            }
            i--;
            j++;
            count++;
        }
    }

}

public class PalindromicSubstring {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String s = sc.nextLine();

        Solution sol = new Solution();
        System.out.println("Longest palindromic substring: " + sol.countSubstrings(s));
    }
}