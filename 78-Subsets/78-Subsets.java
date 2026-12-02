// Last updated: 12/2/2026, 10:55:04 AM
1
2import java.util.*;
3
4class Solution {
5
6    static void backtracking(int[] nums, List<List<Integer>> lst,List<Integer> l, int i) {
7
8        if (i >= nums.length) {
9            lst.add(new ArrayList<>(l));
10            return;
11        }
12
13        l.add(nums[i]);
14        backtracking(nums, lst, l, i + 1);
15        l.remove(l.size() - 1);
16        backtracking(nums, lst, l, i + 1);
17    }
18
19    public List<List<Integer>> subsets(int[] nums) {
20
21        List<List<Integer>> lst = new ArrayList<>();
22        List<Integer> l = new ArrayList<>();
23
24        backtracking(nums, lst, l, 0);
25
26        return lst;
27    }
28}
29