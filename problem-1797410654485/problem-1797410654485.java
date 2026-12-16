// Last updated: 12/16/2026, 2:14:14 PM
1class Solution {
2    public int[] relativeSortArray(int[] arr1, int[] arr2) {
3        HashMap<Integer, Integer> hm = new HashMap<>();
4        int res[] = new int[arr1.length];
5        for(int i = 0; i < arr1.length; i++) {
6            hm.put(arr1[i], hm.getOrDefault(arr1[i], 0) + 1);
7        }
8
9        int k = 0;
10
11        for(int i = 0; i < arr2.length; i++) {
12            int count = hm.get(arr2[i]);
13
14            for(int j = 0; j < count; j++) {
15                res[k++] = arr2[i];
16            }
17
18            hm.remove(arr2[i]);
19        }
20        Arrays.sort(arr1);
21        for(int i = 0; i < arr1.length; i++) {
22            if(hm.containsKey(arr1[i])) {
23                res[k++] = arr1[i];
24                hm.put(arr1[i], hm.get(arr1[i]) - 1);
25                if(hm.get(arr1[i]) == 0) {
26                    hm.remove(arr1[i]);
27                }
28            }
29        }
30        return res;
31    }
32}