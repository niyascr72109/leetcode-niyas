// Last updated: 12/15/2026, 4:05:52 PM
1class Solution {
2    public List<List<Integer>> threeSum(int[] nums) {
3        Arrays.sort(nums);
4        List<List<Integer>> lst = new ArrayList<>();
5        for(int i=0;i<nums.length;i++){
6            if(i>0 && nums[i] == nums[i-1]) continue;
7            int j = i+1;
8            int k = nums.length-1;
9            while(j<k){
10                int total = nums[i] + nums[j] + nums[k];
11                if(total < 0) j++;
12                else if(total > 0) k--;
13                else{
14                    List<Integer> l = new ArrayList<>();
15                    l.add(nums[i]);
16                    l.add(nums[j]);
17                    l.add(nums[k]);
18
19                    j++;
20                    k--;
21
22                    lst.add(l);
23
24                    while(j<k && nums[j] == nums[j-1]) j++;
25                    while(j<k && nums[k] == nums[k+1]) k--;
26                }
27            }
28        }
29        return lst;
30    }
31}