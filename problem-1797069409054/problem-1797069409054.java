// Last updated: 12/12/2026, 3:26:49 PM
1class Solution {
2    public int[] findIntersectionValues(int[] nums1, int[] nums2) {
3        int arr[] = new int[2];
4        Set<Integer> s1 = new HashSet<>();
5        Set<Integer> s2 = new HashSet<>();
6
7        int c1 = 0;
8        int c2 = 0;
9        for(int i=0;i<nums1.length;i++){
10            if(s1.add(nums1[i]));
11        }
12
13        for(int i=0;i<nums2.length;i++){
14            if(s2.add(nums2[i]));
15        }
16
17        
18        for(int i=0;i<nums1.length;i++){
19            if(s2.contains(nums1[i])) c1++;
20        }
21
22        for(int i=0;i<nums2.length;i++){
23            if(s1.contains(nums2[i])) c2++;
24        }
25
26        arr[0] = c1;
27        arr[1] = c2;
28        return arr;
29    }
30}