// Last updated: 12/9/2026, 9:59:59 AM
1class Solution {
2    public int[] runningSum(int[] nums) {
3        int num = nums[0];
4        for(int i=1;i<nums.length;i++){
5            num+=nums[i];
6            nums[i] = num;
7        }
8        return nums;
9    }
10}