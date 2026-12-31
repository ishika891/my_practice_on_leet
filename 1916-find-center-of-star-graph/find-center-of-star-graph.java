class Solution {
    public int findCenter(int[][] edges) {
        HashMap<Integer,Integer> map= new HashMap<>();
        for(int i=0;i<edges.length;i++){
            for(int j=0;j<edges[i].length;j++){
                int a=edges[i][j];
                if(map.containsKey(a)){
                    map.put(a,map.get(a)+1);
                }
                else{
                    map.put(a,1);
                }
            }
        }
        for(int x:map.keySet()){
            if(map.get(x)==edges.length){
                return x;
            }
        }
        return -1;
    }
}