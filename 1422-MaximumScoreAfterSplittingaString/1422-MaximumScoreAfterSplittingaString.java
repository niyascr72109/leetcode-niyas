// Last updated: 12/9/2026, 3:47:10 PM
1class Solution {
2    public int maxScore(String s) {
3        int max = 0;
4
5        for(int i = 1; i < s.length(); i++) {
6            String left = s.substring(0, i);
7            String right = s.substring(i);
8
9            int l_num = 0;
10            int r_num = 0;
11
12            for(int j = 0; j < left.length(); j++) {
13                if(left.charAt(j) == '0') {
14                    l_num++;
15                }
16            }
17
18            for(int j = 0; j < right.length(); j++) {
19                if(right.charAt(j) == '1') {
20                    r_num++;
21                }
22            }
23
24            max = Math.max(max, l_num + r_num);
25        }
26
27        return max;
28    }
29}