// Last updated: 12/10/2026, 9:30:33 AM
1class Solution {
2    public boolean isPalindrome(String s) {
3        int l = 0;
4        int r = s.length()-1;
5        s=s.toLowerCase();
6        while(l<r){
7            if(!Character.isLetterOrDigit(s.charAt(l))) l++;
8            else if(!Character.isLetterOrDigit(s.charAt(r))) r--;
9            else if(s.charAt(l) != s.charAt(r)) return false;
10            else{
11                l++;
12                r--;
13            }
14        }
15        return true;
16    }
17}