// Last updated: 12/16/2026, 1:53:54 PM
1class Solution {
2    public int[] sortArrayByParityII(int[] nums) {
3        int i = 0;
4        int j = 1;
5        while(i<nums.length && j<nums.length){
6            if(nums[i]%2 == 0) i+=2;
7            else if(nums[j]%2 != 0) j+=2;
8            else{
9                int temp = nums[i];
10                nums[i] = nums[j];
11                nums[j] = temp;
12                i+=2;
13                j+=2;
14            }
15        }
16        return nums;
17    }
18}