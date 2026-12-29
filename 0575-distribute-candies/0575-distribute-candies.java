class Solution {
    public int distributeCandies(int[] candyType) {
        HashSet<Integer> hash = new HashSet<>();
        for(int i : candyType){
            hash.add(i);
        }
        if(hash.size()>=(candyType.length/2)){
            return candyType.length/2;
        }
        else{
            return hash.size();
        }
        
    }
}