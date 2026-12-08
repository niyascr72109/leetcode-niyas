// Last updated: 12/8/2026, 9:09:23 AM
1class Solution {
2    public int findKthLargest(int[] nums, int k) {
3        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
4        for(int num : nums){
5            pq.add(num);
6        }
7        for(int i=0;i<k-1;i++) pq.poll();
8        return pq.poll();
9    }
10}