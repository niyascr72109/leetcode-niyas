// Last updated: 12/10/2026, 9:51:37 AM
1class Solution {
2    public int firstUniqChar(String s) {
3        HashMap<Character,Integer> hm  = new HashMap<>();
4        for(int i=0;i<s.length();i++){
5            hm.put(s.charAt(i),hm.getOrDefault(s.charAt(i),0)+1);
6        }
7
8        for(int i=0;i<s.length();i++){
9            char ch = s.charAt(i);
10            if(hm.get(ch) == 1) return i;
11        }
12        return -1;
13    }
14}