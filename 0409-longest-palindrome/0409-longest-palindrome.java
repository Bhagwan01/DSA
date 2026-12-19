class Solution {
    public int longestPalindrome(String s) {
        int[] freq=new int[59];
        if(s.length()==1){
            return 1;
        }
        for(int i=0;i<s.length();i++){
            freq[s.charAt(i)-'A']++;
        }
        int ans=0;
        boolean flag=false;
        for(int i=0;i<59;i++){
            if(freq[i]%2==0){
                ans+=freq[i];
            }else{
                ans+=freq[i]-1;
                flag=true;
            }
        }
        if(flag){
            ans++;
        }
        return ans;
    }
}