class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> temp=new ArrayList<>();
        HashSet<Integer> set=new HashSet<>();
        for(int i=0;i<nums.length;i++){
            set.add(nums[i]);
        }
        helper(0,set,temp,ans,nums);
        return ans;
    }
    public void helper(int idx,HashSet<Integer> set,List<Integer> temp,List<List<Integer>> ans,int[] nums){
        if(temp.size()==nums.length){
            List<Integer> t=new ArrayList<>(temp);
            ans.add(t);
            return;
        }
        if(idx>=nums.length){
            return;
        }
        for(int i=0;i<nums.length;i++){
            if(set.contains(nums[i])){
                set.remove(nums[i]);
                temp.add(nums[i]);
                helper(idx+1,set,temp,ans,nums);
                temp.remove(temp.size()-1);
                set.add(nums[i]);
            }
        }
    }
}