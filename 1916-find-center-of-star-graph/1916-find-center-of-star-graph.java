class Solution {
    public int findCenter(int[][] edges) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int c = 1;
        int s = edges.length;
        for(int i = 0; i < s;i++){
            int l = edges[i].length;
            for(int j = 0; j < l; j++){
                if(map.containsKey(edges[i][j])){
                    c = map.get(edges[i][j]);
                    map.put(edges[i][j], c + 1);

                }else{
                    map.put(edges[i][j], 1);
                }
            }
        }
        int maxKey = map.entrySet().stream().max(Map.Entry.comparingByValue()).get().getKey();
        return maxKey;
    }
}