// Last updated: 12/10/2026, 10:09:21 AM
1class Solution {
2    public boolean canConstruct(String ransomNote, String magazine) {
3        HashMap<Character,Integer> hm = new HashMap<>();
4        for(int i=0;i<magazine.length();i++){
5            char ch = magazine.charAt(i);
6            hm.put(ch,hm.getOrDefault(ch,0)+1);
7        }
8
9        for(int i=0;i<ransomNote.length();i++){
10            if(hm.containsKey(ransomNote.charAt(i))){
11                hm.put(ransomNote.charAt(i),hm.get(ransomNote.charAt(i))-1);
12                if(hm.get(ransomNote.charAt(i)) == 0) hm.remove(ransomNote.charAt(i));
13            }
14            else if(!hm.containsKey(ransomNote.charAt(i))) return false;
15        }
16
17        return true;
18    }
19}