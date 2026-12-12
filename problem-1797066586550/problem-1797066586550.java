// Last updated: 12/12/2026, 2:39:46 PM
1class Solution {
2    public int arithmeticTriplets(int[] nums, int diff) {
3        HashSet<Integer> hm = new HashSet<>();
4        int ans = 0;
5        for(int i=0;i<nums.length;i++){
6            int x = nums[i] ;
7            if(hm.contains(x-diff) && hm.contains(x-diff*2)) ans++;
8            
9            hm.add(nums[i]);
10        }
11        return ans;
12    }
13}