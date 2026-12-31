class Solution {
    public int findCenter(int[][] edges) {
        int n = edges.length;
        int m = edges[0].length;
        HashMap<Integer, Integer> hash = new HashMap<>();
        for(int i=0;i<n;i++){
           for(int j =0;j<2;j++) {
            hash.put(edges[i][j], hash.getOrDefault(edges[i][j],0)+1);
           }
        }
        for(int i: hash.keySet()) {
            if(hash.get(i) == n)
                return i;
        }
        return 0;
    }
}