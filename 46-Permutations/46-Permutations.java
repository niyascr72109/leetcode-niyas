// Last updated: 12/7/2026, 9:46:16 PM
1class Solution {
2
3    public void permutation(int[] arr,List<List<Integer>> ans,List<Integer> l,boolean freq[]){
4        if(l.size() == arr.length){
5            ans.add(new ArrayList<>(l));
6            return;
7        }
8        for(int i=0;i<arr.length;i++){
9            if(!freq[i]){
10                freq[i] = true;
11                l.add(arr[i]);
12                permutation(arr,ans,l,freq);
13                l.remove(l.size()-1);
14                freq[i] = false;
15            }
16        }
17    }
18    public List<List<Integer>> permute(int[] nums) {
19        List<List<Integer>> ans = new ArrayList<>();
20        boolean[] freq = new boolean[nums.length];
21        permutation(nums,ans,new ArrayList<>(),freq);
22        return ans;
23    }
24}