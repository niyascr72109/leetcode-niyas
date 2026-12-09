// Last updated: 12/9/2026, 10:11:42 AM
1class NumArray {
2    int [] P;
3    public NumArray(int[] nums) {
4        P = new int[nums.length];
5        P[0]=nums[0];
6        for(int i=1;i<nums.length;i++) P[i]=nums[i]+P[i-1];
7    }
8    
9    public int sumRange(int left, int right) {
10        if(left==0) return P[right];
11        return P[right]-P[left-1];
12    }
13}
14
15/**
16 * Your NumArray object will be instantiated and called as such:
17 * NumArray obj = new NumArray(nums);
18 * int param_1 = obj.sumRange(left,right);
19 */