// Last updated: 12/6/2026, 4:02:52 PM
1
2import java.util.*;
3
4class Solution {
5
6    private void findCombinations(int ind, int[] arr, int target,List<List<Integer>> ans,List<Integer> ds) {
7
8        if (target == 0) {
9            ans.add(new ArrayList<>(ds));
10            return;
11        }
12
13        for (int i = ind; i < arr.length; i++) {
14
15            // Skip duplicate elements at the same level
16            if (i > ind && arr[i] == arr[i - 1]) {
17                continue;
18            }
19
20            // Stop if current element exceeds target
21            if (arr[i] > target) {
22                break;
23            }
24
25            ds.add(arr[i]);
26
27            // Move to next index (each element used once)
28            findCombinations(i + 1, arr, target - arr[i], ans, ds);
29
30            // Backtrack
31            ds.remove(ds.size() - 1);
32        }
33    }
34
35    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
36
37        List<List<Integer>> ans = new ArrayList<>();
38
39        Arrays.sort(candidates);
40
41        findCombinations(0, candidates, target, ans, new ArrayList<>());
42
43        return ans;
44    }
45}
46