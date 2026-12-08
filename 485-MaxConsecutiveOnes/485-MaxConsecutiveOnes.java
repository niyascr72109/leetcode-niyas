// Last updated: 12/8/2026, 9:49:11 AM
1class Solution {
2    public int findMaxConsecutiveOnes(int[] nums) {
3        int c = 0;
4        int r = 0;
5        int max = 0;
6        while(r<nums.length){
7            if(nums[r] == 1){
8                c++;
9                if(c>max) max =  c;
10            }
11            else c=0;
12            r++;
13        }
14        return max;
15    }
16}