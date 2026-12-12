class Solution {
    public int maxCoins(int[] nums) {
        int[][] dp=new int[nums.length+2][nums.length+2];
         int[] arr=new int[nums.length+2];
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr.length;j++){
                dp[i][j]=-1;
            }
        }
       
        arr[0]=1;
        for(int i=0;i<nums.length;i++){
            arr[i+1]=nums[i];
        }
        arr[arr.length-1]=1;
        return helper(1,nums.length,arr,dp);
    }
    int helper(int i,int j,int[] arr,int[][] dp){
        if(i>j){
            return 0;
        }
        int max=(int)-1e9;
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        for(int k=i;k<=j;k++){
            int ans=arr[i-1]*arr[k]*arr[j+1]+helper(i,k-1,arr,dp)+helper(k+1,j,arr,dp);
            max=Math.max(ans,max);
        }
        return dp[i][j]=max;

    }
}