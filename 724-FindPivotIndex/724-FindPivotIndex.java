// Last updated: 12/9/2026, 11:57:52 AM
1class Solution {
2    public int pivotIndex(int[] nums) {
3        int prefix[] = new int[nums.length];
4        int sufix[] = new int[nums.length];
5        prefix[0] = nums[0];
6        sufix[nums.length-1] = nums[nums.length-1];
7        for(int i=1;i<nums.length;i++){
8            prefix[i] = prefix[i-1] + nums[i];
9        }
10        for(int i=nums.length-2;i>=0;i--){
11            sufix[i] = nums[i] + sufix[i+1];
12        }
13
14        for(int i=0;i<nums.length;i++){
15            int l = 0;
16            int r = 0;
17            if(i!=0) l = prefix[i-1];
18            if(i!=nums.length-1) r = sufix[i+1];
19            if(l == r) return i;
20        }
21        return -1;
22    }
23}