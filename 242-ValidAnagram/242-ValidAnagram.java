// Last updated: 12/10/2026, 9:43:54 AM
1class Solution {
2    public boolean isAnagram(String s, String t) {
3        if(s.length() != t.length()) return false;
4        HashMap<Character,Integer> hm = new HashMap<>();
5        for(int i=0;i<s.length();i++){
6            char ch = s.charAt(i);
7            hm.put(ch,hm.getOrDefault(ch,0)+1);
8        }
9
10        for(int i=0;i<t.length();i++){
11            char ch = t.charAt(i);
12            if(!hm.containsKey(ch)) return false;
13            if(hm.get(ch) > 0) {
14                hm.put(ch,hm.get(ch)-1);
15            }
16            else {
17                return false;
18            }
19        }
20
21        return true;
22    }
23}
24
25