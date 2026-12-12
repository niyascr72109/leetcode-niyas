// Last updated: 12/12/2026, 10:04:48 AM
1class Solution {
2    public int sumOfUnique(int[] nums) {
3        int sum = 0;
4        HashMap<Integer,Integer> hm = new HashMap<>();
5        for(int i=0;i<nums.length;i++) hm.put(nums[i],hm.getOrDefault(nums[i],0)+1);
6
7        for(int i=0;i<nums.length;i++){
8            if(hm.get(nums[i]) == 1) sum+=nums[i];
9        }
10        return sum;
11    }
12}