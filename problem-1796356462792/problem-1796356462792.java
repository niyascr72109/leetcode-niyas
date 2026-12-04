// Last updated: 12/4/2026, 9:24:22 AM
1class Solution {
2    public int firstMatchingIndex(String s) {
3        int l = 0;
4        int len = s.length();
5        int res = -1;
6        while(l<=len/2){
7            if(s.charAt(l) == s.charAt(len-l-1)){
8                res = l;
9                break;
10            }
11            l++;
12        }
13        return res;
14    }
15}