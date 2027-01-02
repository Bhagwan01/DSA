class TimeMap {
    HashMap<String,ArrayList<Pair>> map;

    public TimeMap() {
        map=new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        if(!map.containsKey(key)){
            ArrayList<Pair> list=new ArrayList<>();
            list.add(new Pair(timestamp,value));
            map.put(key,list);
        }else{
            map.get(key).add(new Pair(timestamp,value));
        }
    }
    
    public String get(String key, int timestamp) {
        String ans="";
        if(map.containsKey(key)){
            ArrayList<Pair> arr=map.get(key);
            int st=0;
            int end=arr.size()-1;
            while(st<=end){
                int mid=(st+end)/2;
                int time=arr.get(mid).timestamp;
                if(time==timestamp){
                  return arr.get(mid).value;
                }else if(time<timestamp){
                    ans=arr.get(mid).value;
                    st=mid+1;
                }else{
                    end=mid-1;
                }
            }
        }
        return ans;
        
    }
}
class Pair{
    int timestamp;
    String value;
    Pair(int a,String val){
        timestamp=a;
        value=val;
    }
}

/**
 * Your TimeMap object will be instantiated and called as such:
 * TimeMap obj = new TimeMap();
 * obj.set(key,value,timestamp);
 * String param_2 = obj.get(key,timestamp);
 */