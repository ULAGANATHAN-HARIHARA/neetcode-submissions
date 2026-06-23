class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> main = new ArrayList<>();
  
for(int i = 0;i<nums.length-2;i++){
    for(int j = i+1;j<nums.length-1;j++){
        for(int k = j+1;k < nums.length;k++){
            if( i != j && j != k && k  != i){
         int sum = nums[i] + nums[j] + nums[k];
         if(sum == 0){
             List<Integer> triplet = Arrays.asList(nums[i], nums[j], nums[k]);
         Collections.sort(triplet);
          if (!main.contains(triplet)) {
                            main.add(triplet);
            }
        }
            }
        //main.add(list);
            }

    }
        }
        return main;
    }
}
