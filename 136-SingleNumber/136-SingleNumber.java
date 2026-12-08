// Last updated: 12/8/2026, 9:20:42 AM
1class Solution {
2    public int singleNumber(int[] nums) {
3        HashMap<Integer,Integer> hm = new HashMap<>();
4        for(int num : nums){
5            hm.put(num,hm.getOrDefault(num,0)+1);
6        }
7        for(int num : nums){
8            if(hm.get(num) == 1) return num;
9        }
10        return -1;
11    }
12}