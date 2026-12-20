class Solution {
    public long extremumRatioSum(int[] nums) {
        long ans=0;
        long valid_sub=0;
        for(int i=0;i<nums.length;i++){
            if(i>0 && nums[i]==nums[i-1]){
                valid_sub++;
            }else{
                valid_sub=1;
            }
            ans+=valid_sub;
        }
        return ans;

    }
}