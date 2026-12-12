// Last updated: 12/12/2026, 1:51:21 PM
1class Solution {
2    public int numOfStrings(String[] patterns, String word) {
3        int c = 0;
4        for(int i=0;i<patterns.length;i++){
5            if(word.contains(patterns[i])) c++;
6        }
7        return c;
8    }
9}