// Last updated: 12/9/2026, 3:04:09 PM
1class Solution {
2    public int minStartValue(int[] nums) {
3        int sum = 0;
4        int min = 0;
5
6        for(int i = 0; i < nums.length; i++) {
7            sum += nums[i];
8
9            if(sum < min) {
10                min = sum;
11            }
12        }
13
14        return 1 - min;
15    }
16}