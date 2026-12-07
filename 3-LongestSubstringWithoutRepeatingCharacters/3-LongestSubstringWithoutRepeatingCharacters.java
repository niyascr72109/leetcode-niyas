// Last updated: 12/7/2026, 8:50:28 PM
1class Solution {
2    public int lengthOfLongestSubstring(String s) {
3        HashMap<Character,Integer> hm = new HashMap<>();
4        int l = 0;
5        int r = 0;
6        int longest = 0;
7        while(r<s.length()){
8            char ch = s.charAt(r);
9            hm.put(ch,hm.getOrDefault(ch,0)+1);
10            while(hm.get(ch) > 1){
11                hm.put(s.charAt(l),hm.get(s.charAt(l))-1);
12                l++;
13            }
14            longest = Math.max(longest,r-l+1);
15            r++;
16        }
17        return longest;
18    }
19}