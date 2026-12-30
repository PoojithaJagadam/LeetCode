class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String, Integer> hash = new HashMap<>();
        int n = arr.length;
        int count = 0;
        for(int i=0;i<n;i++) {
            hash.put(arr[i], hash.getOrDefault(arr[i],0)+1);
            
        }
       for(int i=0;i<n;i++) {
        if(hash.get(arr[i]) == 1) {
            count++;
            if(count == k)
                return arr[i];
        } 
       }
        return "";
    }
}