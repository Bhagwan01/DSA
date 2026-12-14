class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<Integer>[] adj=new ArrayList[numCourses];
        for(int i=0;i<numCourses;i++){
            adj[i]=new ArrayList<>();
        }
        for(int i=0;i<prerequisites.length;i++){
            int a=prerequisites[i][0];
            int b=prerequisites[i][1];
            adj[a].add(b);
        }
        boolean visited[]=new boolean[numCourses];
        boolean pathvisited[]=new boolean[numCourses];
        for(int i=0;i<numCourses;i++){
            if(!visited[i]){
                if(dfs(i,visited,adj,pathvisited)){
                    return false;
                }
            }
        }
        return true;
    }
    public boolean dfs(int node,boolean[] visited,List<Integer>[] adj,boolean[] pathvisited){
        visited[node]=true;
        pathvisited[node]=true;
        for(int next:adj[node]){
            if(!visited[next]){
                if(dfs(next,visited,adj,pathvisited)){
                    return true;
                }
            }else{
                if(pathvisited[next]){
                    return true;
                }

            }
        }
        pathvisited[node]=false;
        return false;
    }
}