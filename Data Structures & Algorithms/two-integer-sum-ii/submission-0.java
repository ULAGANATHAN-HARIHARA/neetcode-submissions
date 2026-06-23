class Solution {
    public int[] twoSum(int[] numbers, int target) {
        Map<Integer,Integer> map = new HashMap<>();
        int i = 1;
        for(int n : numbers){
            int sum = target - n; 
            if(map.containsKey(sum)){
             return new int[]{ map.get(sum),i};
            }
            map.put(n,i);
            i++;
        }
        return new int[]{};
    }
}
