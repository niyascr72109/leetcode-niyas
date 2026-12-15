// Last updated: 12/15/2026, 9:56:11 AM
1class Solution {
2    public int minimumDifference(int[] nums, int k) {
3        if(nums.length == 1) return 0;
4        Arrays.sort(nums);
5        int min = Integer.MAX_VALUE;
6        int diff = 0;
7
8        for(int i=0;i<=nums.length-k;i++){
9            diff = nums[i+k-1] - nums[i];
10            min = Math.min(min , diff);
11        }
12        return min;
13    }
14}