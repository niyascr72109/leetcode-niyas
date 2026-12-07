// Last updated: 12/7/2026, 1:52:35 PM
1class Solution {
2    public int fib(int n) {
3        if(n<=1) return n;
4        int sprev = 0;
5        int fprev = 1;
6        for(int i=2;i<=n;i++){
7            int curr = fprev + sprev;
8            sprev = fprev;
9            fprev = curr;
10        }
11        return fprev;
12    }
13}