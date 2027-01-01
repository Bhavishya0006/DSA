class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> ans = new ArrayList<>();
        combination(0,candidates,target,new ArrayList<Integer>(),ans);
        return ans;
    }
    public void combination(int index,int[] arr,int target,List<Integer>comb,List<List<Integer>>ans){
    if(target<0){
        return;
    }
    if(target == 0){
        ans.add(new ArrayList<Integer>(comb));
        return;
    }
    for(int i = index;i<arr.length;i++){
        if(i>index && arr[i] == arr[i-1]){
            continue;
        }
        if(arr[i]>target){
            break;
        }
        comb.add(arr[i]);
        combination(1+i,arr,target-arr[i],comb,ans);
        comb.remove(comb.size() - 1);
    }
    }
}