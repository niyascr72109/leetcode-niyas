// Last updated: 12/16/2026, 2:01:26 PM
1class Solution {
2    public int heightChecker(int[] heights) {
3        int arr[] = heights.clone();
4        int c = 0;
5
6        Arrays.sort(arr);
7        for(int i=0;i<heights.length;i++){
8            if(arr[i] != heights[i]) c++;
9        }
10
11        return c;
12    }
13}