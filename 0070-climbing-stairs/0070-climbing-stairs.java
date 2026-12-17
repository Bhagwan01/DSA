class Solution {
    public int climbStairs(int n) {
        int[] dp=new int[n+1];
        dp[n]=1;
        for(int i=n-1;i>=0;i--){
            int one=dp[i+1];
            int two=0;
            if(i+2<=n){
                two=dp[i+2];
            }
            dp[i]=one+two;
        }
        return dp[0];
    }
    public int helper(int i,int n){
        if(i==n){
            return 1;
        }
        int one=helper(i+1,n);
        int two=0;
        if(i+2<=n){
            two=helper(i+2,n);
        }
        return one+two;
    }
}