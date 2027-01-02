class Solution {
    public String minWindow(String s, String t) {
        if(s.length()==0 || t.length()>s.length()){
            return "";
        }
        int[] freq=new int[59];
        int count=0;
        int ans=(int)1e9;
        for(int i=0;i<t.length();i++){
            freq[t.charAt(i)-'A']++;
        }
        int st=0;
        int idx=-1;
        int lastidx=-1;
        for(int i=0;i<s.length();i++){
         freq[s.charAt(i)-'A']--;
         if(freq[s.charAt(i)-'A']>=0){
            count++;
         }
        //System.out.println(count+" "+i);
         while(count>=t.length()){
            if(i-st+1<=ans){
                ans=Math.min(ans,i-st+1);
                idx=st;
                lastidx=i;
            }
            freq[s.charAt(st)-'A']++;
            if(freq[s.charAt(st)-'A']>0){
                count--;
            }
            st++;
         }

        }
        if(idx==-1 || lastidx==-1){
            return "";
         }
        return s.substring(idx,lastidx+1);
    }
}