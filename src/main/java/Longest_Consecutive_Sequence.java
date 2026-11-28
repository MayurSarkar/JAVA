import java.util.*;

public class Longest_Consecutive_Sequence {
    public int longestConsecutive(int[] nums) {
        int res = 0;
        Set<Integer> store = new HashSet<>();
        for (int num : nums) {
            store.add(num);
        }
        for (int num : nums) {
            int streak = 0, curr = num;
            while (store.contains(curr)) {
                streak++;
                curr++;
            }
            res = Math.max(res, streak);
        }
        return res;
    }

    public static void main(String[] args) {
        Longest_Consecutive_Sequence obj = new Longest_Consecutive_Sequence();

        int[] nums1 = {100, 4, 200, 1, 3, 2};
        System.out.println(obj.longestConsecutive(nums1));

        int[] nums2 = {0,3,2,5,4,6,1,1};
        System.out.println(obj.longestConsecutive(nums2));
    }
}
