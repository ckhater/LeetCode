class Solution {
    public String kthDistinct(String[] arr, int k) {
        int s = arr.length;
        int c = 1;
        boolean f = false;
        HashMap<Integer, String> map = new HashMap<>();
        for(int i = 0; i < s;i++){
            for(int j = 0; j < s; j++){
                if(i == j)
                    continue;
                if(arr[i].equals(arr[j])){
                    f = true;
                }
            }
            if(f == true){
                f = false;
            }
            else{
                map.put(c,arr[i]);
                c++;
            }
        }
        if(map.containsKey(k)){
            return map.get(k);
        }
        return "";
    }
}