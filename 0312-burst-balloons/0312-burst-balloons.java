class Solution {
    public int maxCoins(int[] nums) {
        int[][] dp=new int[nums.length+2][nums.length+2];
         int[] arr=new int[nums.length+2];
        arr[0]=1;
        for(int i=0;i<nums.length;i++){
            arr[i+1]=nums[i];
        }
        arr[arr.length-1]=1;
        for(int i=nums.length;i>=1;i--){
            for(int j=1;j<=nums.length;j++){
                if(i>j) continue;
                int max=(int)-1e9;
                for(int k=i;k<=j;k++){
                    int ans=arr[i-1]*arr[k]*arr[j+1]+dp[i][k-1]+dp[k+1][j];
                    max=Math.max(ans,max);
                }
                dp[i][j]=max;
            }
        }
        return dp[1][nums.length];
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