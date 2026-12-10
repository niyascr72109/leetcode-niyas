// Last updated: 12/10/2026, 10:19:48 AM
1class Solution {
2    public String longestCommonPrefix(String[] strs) {
3        Arrays.sort(strs);
4        String f = strs[0];
5        String l = strs[strs.length-1];
6        int c = 0;
7
8        for(int i=0;i<f.length();i++){
9            if(f.charAt(i) == l.charAt(i)) c++;
10            else break;
11        }
12        if(c == 0) return "";
13        return f.substring(0,c);
14    }
15}