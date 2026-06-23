class Solution {
    public boolean hasDuplicate(int[] nums) {
     Set<Integer> n = new HashSet<>();
    
        for(int k : nums){
            if(!n.contains(k)){
                  n.add(k);
            }
            else{
                return true;
                
            }
        }
    
     
     return false;   
    }
}