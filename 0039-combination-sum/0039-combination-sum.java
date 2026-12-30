class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> temp=new ArrayList<>();
        helper(0,target,candidates,ans,temp);
        return ans;
    }
    public void helper(int idx,int target,int[] nums,List<List<Integer>> ans,List<Integer> temp){
        if(target==0){
            List<Integer> t=new ArrayList<>(temp);
            ans.add(t);
            return;
        }
        if(idx>=nums.length){
            return;
        }
        if(nums[idx]<=target){
            temp.add(nums[idx]);
            helper(idx,target-nums[idx],nums,ans,temp);
            temp.remove(temp.size()-1);
        }
        helper(idx+1,target,nums,ans,temp);
    }
}