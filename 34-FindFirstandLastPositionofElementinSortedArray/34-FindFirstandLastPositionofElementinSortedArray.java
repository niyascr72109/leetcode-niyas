// Last updated: 12/20/2026, 11:57:05 AM
1class Solution {
2
3    public static int lowerBound(int [] nums,int target){
4        int low = 0;
5        int high = nums.length-1;
6        int ans = nums.length;
7        while(low<=high){
8            int mid = low+(high-low) / 2;
9            if(nums[mid] >= target){
10                high = mid-1;
11                ans = mid;
12            }
13            else low = mid+1;
14        }
15        return ans;
16    }
17
18    public static int upperBound(int [] nums,int target){
19        int low = 0;
20        int high = nums.length-1;
21        int ans = nums.length;
22        while(low<=high){
23            int mid = low+(high-low) / 2;
24            if(nums[mid] > target){
25                high = mid-1;
26                ans = mid;
27            }
28            else low = mid+1;
29        }
30        return ans;
31    }
32    public int[] searchRange(int[] nums, int target) {
33        int lb = lowerBound(nums, target);
34        if (lb == nums.length || nums[lb] != target) {
35            return new int[]{-1, -1};
36        }
37        return new int[]{lb,upperBound(nums,target)-1};
38    }
39}