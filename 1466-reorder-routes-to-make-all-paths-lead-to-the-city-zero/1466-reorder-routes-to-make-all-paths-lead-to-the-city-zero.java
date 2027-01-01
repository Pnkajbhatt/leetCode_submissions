class Solution {
    public int minReorder(int n, int[][] connections) {
        int V = n;
        boolean[] vis = new boolean[V];

        List<List<int[]>> list = new ArrayList<>();

        for(int i = 0; i < V; i++){
            list.add(new ArrayList<>());
        }

        for(int[] conn: connections){
            int from = conn[0];
            int to = conn[1];

            list.get(from).add(new int[]{to , 1});
            list.get(to).add(new int[]{from , 0});
        }

        return bfs(0,list,vis);
    }
    public int bfs(int start, List<List<int[]>> list, boolean[] vis){
        int count = 0;

        Queue<Integer> q = new LinkedList<>();
        
        q.offer(start);
        vis[start] = true;
        while(!q.isEmpty()){
            int node  = q.poll();
            

            for(int[] neighbor: list.get(node)){
                int nextNode = neighbor[0];
                int direction = neighbor[1];

                if(!vis[nextNode]){
                    vis[nextNode] = true;
                    if(direction == 1){
                        count++;
                    }

                    q.offer(nextNode);
                }
            }
        }


        return count;
    }
}