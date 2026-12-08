// Last updated: 12/8/2026, 4:17:51 PM
1class Solution {
2    public int[] getConcatenation(int[] nums) {
3        int arr[] = new int[nums.length+nums.length];
4        for(int i=0;i<nums.length;i++){
5            arr[i] = nums[i];
6        }
7        int j = 0;
8        for(int i=nums.length;i<arr.length;i++){
9            if(j<nums.length) arr[i] = nums[j];
10            j++;
11        }
12        return arr;
13    }
14}