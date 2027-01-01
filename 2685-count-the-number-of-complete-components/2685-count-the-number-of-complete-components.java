class Solution {
    public int countCompleteComponents(int n, int[][] edges) {
        int V = n;

        List<List<Integer>> list = new ArrayList<>();

        for(int i = 0; i < V; i++){
            list.add(new ArrayList<>());        
        }

        for(int[] edge: edges){
            int from = edge[0];
            int to = edge[1];

            list.get(from).add(to);
            list.get(to).add(from);
        }



        boolean[] vis = new boolean[V];
        int count = 0;

        for(int i  = 0; i < V; i++){
            if(!vis[i]){
                if(bfs(i,list,vis)){
                    count++;
                }
            }
        }

        return count;
    }
    public boolean bfs(int start , List<List<Integer>> list ,boolean[] vis ){
        Queue<Integer> q = new LinkedList<>();

        vis[start] = true;
        q.add(start);

        int ver = 0;
        int edge = 0;

        while(!q.isEmpty()){
            int node = q.poll();
            ver++;

            edge += list.get(node).size();
            for(int n : list.get(node)){
                if(!vis[n]){
                    vis[n] = true;
                    q.add(n);
                }
            }
        }
        edge /= 2;

        return edge == (ver * (ver - 1)) / 2;
    }

}