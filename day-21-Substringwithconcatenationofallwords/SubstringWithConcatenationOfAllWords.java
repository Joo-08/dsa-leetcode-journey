/* Sliding Window 11
Question :  Substring with Concatenation of All Words(30)
Description : 
You are given a string s and an array of strings words. All the strings of words are of the same length.
A concatenated string is a string that exactly contains all the strings of any permutation of words concatenated.
For example, if words = ["ab","cd","ef"], then "abcdef", "abefcd", "cdabef", "cdefab", "efabcd", and "efcdab" are all concatenated strings. "acdbef" is not a concatenated string because it is not the concatenation of any permutation of words.
Return an array of the starting indices of all the concatenated substrings in s. You can return the answer in any order.
Example 1:
Input: s = "barfoothefoobarman", words = ["foo","bar"]
Output: [0,9]
Explanation:
The substring starting at 0 is "barfoo". It is the concatenation of ["bar","foo"] which is a permutation of words.
The substring startng at 9 is "foobar". It is the concatenation of ["foo","bar"] which is a permutation of words.
Example 2:
Input: s = "wordgoodgoodgoodbestword", words = ["word","good","best","word"]
Output: []
Explanation:
There is no concatenated substring.
Example 3:
Input: s = "barfoofoobarthefoobarman", words = ["bar","foo","the"]
Output: [6,9,12]
Explanation:
The substring starting at 6 is "foobarthe". It is the concatenation of ["foo","bar","the"].
The substring starting at 9 is "barthefoo". It is the concatenation of ["bar","the","foo"].
The substring starting at 12 is "thefoobar". It is the concatenation of ["the","foo","bar"].
Difficulty : Hard
Solution :
*/
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class SubstringWithConcatenationOfAllWords {
    public List<Integer> findSubstring(String s, String[] words) {

        int w = words[0].length(); //getting the length of the first word in the array

        Map<String , Integer> have = new HashMap<>(); //creation of new hashmap

        //filling the have map with words array
        for(String e : words) { 
                have.put(e , have.getOrDefault(e,0)+1); 
        }

        List<Integer> res = new ArrayList<>(); //resultant arraylist

        for (int i =0; i<w ;i++) { //looping through the input string for w times because there are only w(3) different ways to cut the string 
                Map<String , Integer> need = new HashMap<>(); // new map for the needed strings
                int count =0;
                int left = i;

                for (int right = i ; right+w<=s.length() ;right+=w) {
                    String ss = s.substring(right,right+w);

                    if (!have.containsKey(ss)) {
                        need.clear();
                        count=0;
                        left = right+w;
                        continue;
                    }
                    need.put(ss,need.getOrDefault(ss, 0)+1);
                    count++;

                    while (have.get(ss) < need.get(ss)) { 
                        String r = s.substring(left,left+w);
                        need.put(r,need.get(r)-1);
                        left = left+w;
                        count--;
                    }
                    if(count == words.length) res.add(left);
                        
                }
        }
        return res;
}

    public static void main(String[] args) {
        SubstringWithConcatenationOfAllWords sol =
                new SubstringWithConcatenationOfAllWords();

        // [0, 9]
        System.out.println(sol.findSubstring("barfoothefoobarman",
                new String[]{"foo", "bar"}));

        // []
        System.out.println(sol.findSubstring("wordgoodgoodgoodbestword",
                new String[]{"word", "good", "best", "word"}));

        // [6, 9, 12]
        System.out.println(sol.findSubstring("barfoofoobarthefoobarman",
                new String[]{"bar", "foo", "the"}));

        // [8]
        System.out.println(sol.findSubstring("wordgoodgoodgoodbestword",
                new String[]{"word", "good", "best", "good"}));

        // [0, 2, 1]
        System.out.println(sol.findSubstring("aaaaaaaa",
                new String[]{"aa", "aa", "aa"}));

        // []
        System.out.println(sol.findSubstring("foo",
                new String[]{"foobar"}));

        // [0]
        System.out.println(sol.findSubstring("abc",
                new String[]{"a", "b", "c"}));
    }
}