/* Satck : 3
Question :  Generate Parentheses(22)
Description : 
Given n pairs of parentheses, write a function to generate all combinations of well-formed parentheses.
Example 1:
Input: n = 3
Output: ["((()))","(()())","(())()","()(())","()()()"]
Example 2:
Input: n = 1
Output: ["()"]
Constraints:
1 <= n <= 8
Difficulty : Medium
Solution :
*/
import java.util.*;
class Solution {
    public List<String> generateParenthesis(int n) {
        Stack<String> stack = new Stack<>();
        List<String> res = new ArrayList<>();

        backtrack(0,0,n,stack,res);
        return res;
    }
    private void backtrack(int openN, int closedN, int n, Stack<String> stack, List<String> res){
        if (closedN == n && openN == n) {
            res.add(String.join("",stack));
            return;
        }
        if (openN>closedN) {
            stack.push(")");
            backtrack(openN, closedN+1, n, stack, res);
            stack.pop();
        }
        if (openN<n) {
            stack.push("(");
            backtrack(openN+1, closedN, n, stack, res);
            stack.pop();
        }

    }
}

public class GenerateParanthesis {
    public static void main(String[] args) {
        Solution solution = new Solution();

        System.out.println(solution.generateParenthesis(1));
        System.out.println(solution.generateParenthesis(2));
        System.out.println(solution.generateParenthesis(3));
    }
}
