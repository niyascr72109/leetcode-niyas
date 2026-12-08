// Last updated: 12/8/2026, 2:46:56 PM
1class Solution {
2    public int thirdMax(int[] nums) {
3        long first_max = Long.MIN_VALUE;
4        long second_max = Long.MIN_VALUE;
5        long third_max = Long.MIN_VALUE;
6        for(int i=0;i<nums.length;i++){
7            if(nums[i] > first_max){
8                third_max = second_max;
9                second_max = first_max;
10                first_max = nums[i];
11            }
12            else if(second_max < nums[i] && nums[i] != first_max){
13                third_max = second_max;
14                second_max = nums[i];
15            }
16            else if(third_max < nums[i] && second_max != nums[i] && first_max != nums[i]){
17                third_max = nums[i];
18            }
19        }
20        if(third_max == Long.MIN_VALUE) return (int)first_max;
21        return (int)third_max;
22    }
23}