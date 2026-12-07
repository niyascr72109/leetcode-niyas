// Last updated: 12/7/2026, 8:37:47 PM
1class Solution {
2    public boolean isValid(String s) {
3        Stack<Character> st = new Stack<>();
4
5        for(int i = 0; i < s.length(); i++) {
6            char ch = s.charAt(i);
7
8            if(ch == '(' || ch == '{' || ch == '[') {
9                st.push(ch);
10            }
11            else {
12                if(st.isEmpty()) {
13                    return false;
14                }
15
16                if(ch == ')' && st.peek() == '(' ||
17                   ch == '}' && st.peek() == '{' ||
18                   ch == ']' && st.peek() == '[') {
19                    st.pop();
20                }
21                else {
22                    return false;
23                }
24            }
25        }
26
27        return st.isEmpty();
28    }
29}