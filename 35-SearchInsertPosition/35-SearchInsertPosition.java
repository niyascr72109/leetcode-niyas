// Last updated: 12/17/2026, 9:24:46 AM
1class Solution {
2    public int searchInsert(int[] nums, int target) {
3        int l = 0;
4        int r = nums.length-1;
5        while(l<=r){
6            int mid = (l+r) / 2;
7            if(nums[mid] == target) return mid;
8            else if(nums[mid] > target) r = mid-1;
9            else l = mid+1;
10        }
11        return l;
12    }
13}