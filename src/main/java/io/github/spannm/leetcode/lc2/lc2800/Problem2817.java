package io.github.spannm.leetcode.lc2.lc2800;

import io.github.spannm.leetcode.LeetcodeProblem;

import java.util.List;
import java.util.NavigableMap;
import java.util.TreeMap;

/**
 * 2817. Minimum Absolute Difference Between Elements With Constraint.
 */
class Problem2817 extends LeetcodeProblem {

    int minAbsoluteDifference(List<Integer> nums, int x) {
        NavigableMap<Integer, Integer> tm = new TreeMap<>();
        int ans = 1 << 30;
        for (int i = x; i < nums.size(); i++) {
            tm.merge(nums.get(i - x), 1, Integer::sum);
            Integer key = tm.ceilingKey(nums.get(i));
            if (key != null) {
                ans = Math.min(ans, key - nums.get(i));
            }
            key = tm.floorKey(nums.get(i));
            if (key != null) {
                ans = Math.min(ans, nums.get(i) - key);
            }
        }
        return ans;
    }

}
