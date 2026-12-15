// Last updated: 12/15/2026, 10:21:00 AM
1class Solution {
2    public int divisorSubstrings(int num, int k) {
3        String str = String.valueOf(num);
4        int c = 0;
5        for(int i=0;i<=str.length()-k;i++){
6            String s = str.substring(i,i+k);
7            int n = Integer.parseInt(s);
8            if(n != 0 && num % n == 0) c++;
9        }
10        return c;
11    }
12}