// Last updated: 12/4/2026, 9:42:44 AM
1class Solution {
2    public int[] plusOne(int[] digits) {
3
4        for(int i = digits.length - 1; i >= 0; i--) {
5
6            if(digits[i] < 9) {
7                digits[i]++;
8                return digits;
9            }
10
11            digits[i] = 0;
12        }
13
14        int res[] = new int[digits.length + 1];
15        res[0] = 1;
16
17        return res;
18    }
19}