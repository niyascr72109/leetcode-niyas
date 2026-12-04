// Last updated: 12/4/2026, 9:20:09 AM
1class Solution {
2    public List<Integer> findDisappearedNumbers(int[] nums) {
3        Arrays.sort(nums);
4        List<Integer> l = new ArrayList<>();
5        Set<Integer> s = new HashSet<>();
6        for(int num : nums) s.add(num);
7
8        for(int i=1;i<=nums.length;i++){
9            if(!s.contains(i)){
10                l.add(i);
11            }
12        }
13        return l;
14    }
15}