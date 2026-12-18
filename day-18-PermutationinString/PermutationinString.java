import java.util.*;

class Solution {
    public boolean checkInclusion(String s1, String s2) {
        Map<Character,Integer> needed = new HashMap<>();
        Map<Character,Integer> having = new HashMap<>();

         //building the s1 map that is needed
        for(int i=0;i<s1.length();i++){
            char c = s1.charAt(i);
            if (!needed.containsKey(c)) {
                needed.put(c,0);
            }
            needed.put(c,needed.get(c)+1);
        }

        int left =0;
        int right = 0;
         //looping over the second string 
        while (right<s2.length()) { 
            char c = s2.charAt(right);
             //if the incoming character is not in the needed let alone remove it and start from end 
            if(!needed.containsKey(c)){
                right = right+1;
                left = right;
                having.clear();
                continue;
            }
            //filling the having map 
            if(!having.containsKey(c)){
                having.put(c,0);
            }
            having.put(c,having.get(c)+1);
            //if having is more than needed
            while(having.get(c) > needed.get(c)){
                char ch = s2.charAt(left);
                having.put(ch,having.get(ch)-1);
                left = left+1;
            }
             //windowsize 
            int windowsize = right-left+1;

            if(windowsize == s1.length()){
                return true;
            }

        right = right+1;
        }
        return false;
    }
}

public class PermutationinString {
    public static void main(String[] args) {
        Solution sol = new Solution();

        // Test 1: "ba" is a permutation of "ab" inside s2 -> true
        System.out.println(sol.checkInclusion("ab", "eidbaooo"));

        // Test 2: no permutation of "ab" appears contiguously -> false
        System.out.println(sol.checkInclusion("ab", "eidboaoo"));

        // Test 3: s1 longer than s2 -> false
        System.out.println(sol.checkInclusion("abc", "ab"));

        // Test 4: whole string is a permutation -> true
        System.out.println(sol.checkInclusion("abc", "cba"));
    }
}