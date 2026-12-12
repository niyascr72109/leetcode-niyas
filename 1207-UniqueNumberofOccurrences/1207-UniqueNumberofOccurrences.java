// Last updated: 12/12/2026, 9:25:16 AM
1class Solution {
2    public boolean uniqueOccurrences(int[] arr) {
3        HashMap<Integer,Integer> hm = new HashMap<>();
4        for(int i=0;i<arr.length;i++){
5            hm.put(arr[i],hm.getOrDefault(arr[i],0)+1);
6        }
7        HashSet<Integer> hs = new HashSet<>();
8        for(int num : hm.values()){
9            if(hs.contains(num)) return false;
10            hs.add(num);
11        }
12        return true;
13    }
14}