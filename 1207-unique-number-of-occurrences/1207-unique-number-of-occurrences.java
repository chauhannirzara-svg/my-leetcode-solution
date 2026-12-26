class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        HashMap<Integer,Integer> hash = new HashMap<>();
        HashSet<Integer> set = new HashSet<>();
        int max= 0;
        for(int i : arr){
            int sum = hash.getOrDefault(i,0);
            hash.put(i,sum+1);
        }
        for(int i : hash.values()){
            max+=1;
            set.add(i);

        }
        return (max==set.size());
        
    }
}