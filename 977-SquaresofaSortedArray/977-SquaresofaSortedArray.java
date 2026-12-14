// Last updated: 12/14/2026, 8:23:47 PM
1class Solution {
2    public int[] sortedSquares(int[] nums) {
3        int arr[] = new int[nums.length];
4        for(int i=0;i<nums.length;i++){
5            arr[i] = nums[i] * nums[i];
6        }
7
8        Arrays.sort(arr);
9
10        return arr;
11    }
12}