class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> hash  = new HashSet<>();
        for(int i : nums){
                hash.add(i);
            }
        int max =0;    
        for(int i : hash){
            if(!hash.contains(i-1)){
                int count = 1;
                while(hash.contains(i+1)){
                    count++;
                    i++;
                }
                max = Math.max(max,count);
            }
        }
        return max;
        
    }


        
    
}