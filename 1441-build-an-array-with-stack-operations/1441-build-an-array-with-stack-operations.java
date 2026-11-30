class Solution {
    public List<String> buildArray(int[] target, int n) {
        ArrayList<String> arr = new ArrayList<>();

        int idx = 0;
    
        for(int i  = 1  ; i<=n ;i++){
            if(target[idx] == i){
                arr.add("Push");
                idx++;
                if(idx == target.length){
                    return arr;
                }
            }
            else{
                arr.add("Push");
                arr.add("Pop");
            }


        }
        return arr;
        
    }
}