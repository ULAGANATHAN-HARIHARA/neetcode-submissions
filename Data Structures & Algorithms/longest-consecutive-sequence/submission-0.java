class Solution {
    public int longestConsecutive(int[] nums) {
       Set<Integer> set = new HashSet<>();
       for(int i = 0;i<nums.length;i++){
       set.add(nums[i]);
       }
       int ans  = 0;
        for(int n:nums){
            if(!set.contains(n-1)){
                int initial= 1;
            while(set.contains( n + initial)){
                initial++;

            }
            ans = Math.max(ans,initial);

            }
        }
            return ans;
        }
       } 
    
