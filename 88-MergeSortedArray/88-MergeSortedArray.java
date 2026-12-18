// Last updated: 12/18/2026, 12:07:45 PM
1class Solution {
2    public void merge(int[] nums1, int m, int[] nums2, int n) {
3        int j = nums1.length-1;
4        while(n > 0 && m > 0){
5            if(nums1[m-1] >= nums2[n-1]){
6                nums1[j] = nums1[m-1];
7                m--;
8            }
9            else{
10                nums1[j] = nums2[n-1];
11                n--;
12            }
13            j--; 
14        }
15        while(n > 0){
16            nums1[j] = nums2[n-1];
17            j--;
18            n--;
19        }
20
21    }
22}