// Last updated: 12/6/2026, 3:14:23 PM
1class Solution {
2
3    private void combination(int ind,int arr[],int target,List<List<Integer>> ans,List<Integer> l){
4        if(ind == arr.length){
5            if(target == 0) ans.add(new ArrayList(l));
6            return;
7        }
8
9        if(arr[ind] <= target){
10            l.add(arr[ind]);
11            combination(ind,arr,target-arr[ind],ans,l);
12            l.remove(l.size()-1);
13        }
14        combination(ind+1,arr,target,ans,l);
15    }
16    public List<List<Integer>> combinationSum(int[] candidates, int target) {
17        List<List<Integer>> ans = new ArrayList<>();
18        combination(0,candidates,target,ans,new ArrayList<>());
19        return ans;
20    }
21}