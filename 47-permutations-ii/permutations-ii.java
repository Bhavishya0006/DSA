class Solution {
    public List<List<Integer>> permuteUnique(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        boolean[] view = new boolean[nums.length];
        Arrays.sort(nums);
        permutations(nums,view,new ArrayList<>(),ans);
        return ans; 
    }
    public void permutations(int[] arr, boolean[] view,List<Integer>curr,List<List<Integer>>ans){
     if(arr.length == curr.size()){
       
        ans.add(new ArrayList(curr));
         return;
        }
     for(int i=0;i<arr.length;i++){
        if(view[i]){
            continue;
        }
        if (i > 0 && arr[i] == arr[i - 1] && !view[i - 1]) {
                continue;
            }
        curr.add(arr[i]);
        view[i] = true;
        permutations(arr,view,curr,ans);
        curr.remove(curr.size()-1);
        view[i] = false;
     }
    }
}