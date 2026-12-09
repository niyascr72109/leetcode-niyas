// Last updated: 12/9/2026, 4:24:50 PM
1class Solution {
2    public int[] leftRightDifference(int[] nums) {
3        int n = nums.length;
4        int prefix[] = new int[n];
5        int sufix[] = new int[n];
6        prefix[0] = nums[0];
7        sufix[n-1] = nums[n-1]; 
8        for(int i=1;i<n;i++){
9            prefix[i] = prefix[i-1] + nums[i];
10        }
11
12        for(int i=n-2;i>=0;i--){
13            sufix[i] = nums[i] + sufix[i+1];
14        }
15
16        for(int i=0;i<n;i++){
17            nums[i] = Math.abs(prefix[i] - sufix[i]);
18        }
19
20        return nums;
21
22    }
23}