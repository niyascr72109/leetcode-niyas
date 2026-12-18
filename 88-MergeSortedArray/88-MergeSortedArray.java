// Last updated: 12/18/2026, 11:46:28 AM
1class Solution {
2    public void merge(int[] nums1, int m, int[] nums2, int n) {
3        int j = 0;
4        for(int i=m;i<nums1.length;i++){
5            if(j<nums2.length){
6            nums1[i] = nums2[j];
7            j++;
8            }
9        }
10        Arrays.sort(nums1);
11    }
12}