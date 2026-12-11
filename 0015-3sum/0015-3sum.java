class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> ans=new ArrayList<>();
        for(int i=0;i<nums.length-2;i++){
            if(nums[i]>0){
                break;
            }
            int target=-nums[i];
            int j=i+1;
            if(i>0 && nums[i]==nums[i-1]){
                continue;
            }
            int k=nums.length-1;
            while(j<k){
                int sum=nums[j]+nums[k];
                if(sum==target){
                    List<Integer> temp=new ArrayList<>();
                    temp.add(nums[i]);
                    temp.add(nums[j]);
                    temp.add(nums[k]);
                    ans.add(temp);
                    j++;k--;
                    while(j<k && nums[j]==nums[j-1]){
                        j++;
                    }
                }else if(sum<target){
                    j++;
                }else{
                    k--;
                }
            }
            
        }
        return ans;
    }
}