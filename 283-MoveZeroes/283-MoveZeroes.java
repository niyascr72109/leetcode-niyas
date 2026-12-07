// Last updated: 12/7/2026, 8:18:19 PM
1class Solution {
2    public void moveZeroes(int[] nums) {
3        int l = 0;
4        int r = 0;
5        while(r<nums.length){
6            if(nums[r] != 0){
7                int temp = nums[l];
8                nums[l] = nums[r];
9                nums[r] = temp;
10                l++;
11            }
12            r++;
13        }
14    }
15}