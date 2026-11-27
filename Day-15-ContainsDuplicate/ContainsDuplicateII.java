import java.util.HashSet;
public class ContainsDuplicateII {

    static class Solution {
        public boolean containsNearbyDuplicate(int[] nums, int k) {
            int n = nums.length;
            HashSet<Integer> hs = new HashSet<>();
            for(int i=0;i<n;i++){
                if(hs.contains(nums[i])){
                    return true;
                }
                hs.add(nums[i]);
                if(hs.size()>=k){
                    hs.remove(nums[i-k]);
                }
            }
        return false;
    }
    }

    public static void main(String[] args) {
        Solution sol = new Solution();

        int[] test1 = {1, 2, 3, 1};
        System.out.println(sol.containsNearbyDuplicate(test1, 3)); // true

        int[] test2 = {1, 0, 1, 1};
        System.out.println(sol.containsNearbyDuplicate(test2, 1)); // true

        int[] test3 = {1, 2, 3, 1, 2, 3};
        System.out.println(sol.containsNearbyDuplicate(test3, 2)); // false

        int[] test4 = {5, 6, 7, 5};
        System.out.println(sol.containsNearbyDuplicate(test4, 2)); // false

        int[] test5 = {1, 2, 1};
        System.out.println(sol.containsNearbyDuplicate(test5, 1)); // false
    }
}