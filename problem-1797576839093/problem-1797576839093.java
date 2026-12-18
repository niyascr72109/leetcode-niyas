// Last updated: 12/18/2026, 12:23:59 PM
1class Solution {
2    public int removeElement(int[] nums, int val) {
3        int l = 0;
4        int r = 0;
5        while(r<nums.length){
6            if(nums[r]!=val){
7                int temp = nums[r];
8                nums[r] = nums[l];
9                nums[l] = temp;
10                l++;
11            }
12            r++;
13        }
14        return l;
15    }
16}