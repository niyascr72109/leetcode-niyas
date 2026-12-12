// Last updated: 12/12/2026, 2:03:10 PM
1class Solution {
2    public char repeatedCharacter(String s) {
3        HashMap<Character,Integer> hm = new HashMap<>();
4        int n = s.length();
5        for(int i=0;i<n;i++){
6            char ch = s.charAt(i);
7            hm.put(ch,hm.getOrDefault(ch,0)+1);
8            if(hm.containsKey(ch)){
9                if(hm.get(ch) == 2){
10                    return ch;
11                }
12            }
13        }
14        return '\0';
15    }
16}