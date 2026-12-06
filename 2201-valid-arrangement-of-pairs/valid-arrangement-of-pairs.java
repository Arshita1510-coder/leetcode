class Solution {
    Map<Integer,List<Integer>>map=new HashMap<>();
    List<Integer>path=new ArrayList<>();
    
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer,Integer>indegree=new HashMap<>();
        Map<Integer,Integer>outdegree=new HashMap<>();
        for(int[]p:pairs){
            int u=p[0];
            int v=p[1];
            map.computeIfAbsent(u,k->new ArrayList<>()).add(v);
            outdegree.put(u,outdegree.getOrDefault(u,0)+1);
            indegree.put(v,indegree.getOrDefault(v,0)+1);
        }
        int start=pairs[0][0];
        for(int node:outdegree.keySet()){
            int in=indegree.getOrDefault(node,0);
            int out=outdegree.get(node);
            if(out-in==1){
                start=node;
                break;
            }
        }
        dfs(start);
        Collections.reverse(path);
        int[][]ans=new int[pairs.length][2];
        for(int i=0;i<pairs.length;i++){
            ans[i][0]=path.get(i);
            ans[i][1]=path.get(i+1);
        }
        return ans;
    }
    void dfs(int node){
        List<Integer>neighbours=map.get(node);
        while(neighbours!=null&&!neighbours.isEmpty()){
            int next=neighbours.remove(neighbours.size()-1);
            dfs(next);
        }
        path.add(node);
    }
}