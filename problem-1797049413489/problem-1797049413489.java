// Last updated: 12/12/2026, 9:53:33 AM
1class Solution {
2    public boolean checkIfExist(int[] arr) {
3        HashMap<Integer,Integer> hm = new HashMap<>();
4
5        for(int i = 0; i < arr.length; i++) {
6
7            if(hm.containsKey(arr[i] * 2) ||
8               (arr[i] % 2 == 0 && hm.containsKey(arr[i] / 2))) {
9                return true;
10            }
11
12            hm.put(arr[i], i);
13        }
14
15        return false;
16    }
17}