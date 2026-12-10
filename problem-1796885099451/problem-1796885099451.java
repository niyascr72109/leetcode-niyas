// Last updated: 12/10/2026, 12:14:59 PM
1class Solution {
2    public String longestPalindrome(String s) {
3        int max = 0;
4        int start = 0;
5        for (int i = 0; i < s.length(); i++) {
6            int l = i;
7            int r = i;
8            while(l>=0 && r<s.length() && s.charAt(l) == s.charAt(r)){
9                if(max < r-l+1){
10                    max = r-l+1;
11                    start = l;
12                }
13                r++;
14                l--;
15            }
16            l = i;
17            r = i+1;
18
19            while(l>=0 && r<s.length() && s.charAt(l) == s.charAt(r)){
20                if(max < r-l+1){
21                    max = r-l+1;
22                    start = l;
23                }
24                r++;
25                l--;
26            }
27        }
28
29        return s.substring(start,start+max);
30    }
31}