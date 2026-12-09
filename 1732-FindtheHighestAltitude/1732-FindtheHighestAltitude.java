// Last updated: 12/9/2026, 2:00:00 PM
1class Solution {
2    public int largestAltitude(int[] gain) {
3        int prefix[] = new int[gain.length+1];
4        prefix[0] = 0;
5        int j = 0;
6        for(int i=1;i<gain.length+1;i++){
7            if(j<gain.length) prefix[i] = prefix[i-1] + gain[j];
8            j++;
9        }
10        int high = Integer.MIN_VALUE;
11        for(int i=1;i<prefix.length;i++){
12            if(high < prefix[i]) high = prefix[i];
13        }
14        return high<0 ? 0 : high;
15    }
16}