class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<Integer,List<String>> map = new HashMap<>();
    List<List<String>> list = new ArrayList<List<String>>();
    //int m = 1;
    int count [] = {2,3,5,7,11,13,17,19,23,29,31,37,41,43,47,53,59,61,67,71,73,79,83,89,97,101,103};
    for(String s : strs){
     int   m = 1;
        for(int i = 0;i<s.length();i++){
        
           m  *= count[s.charAt(i) - 'a'];
        }
        if(map.containsKey(m)){
            map.get(m).add(s);
        }
        else{
            map.put(m,new ArrayList<String>());
            map.get(m).add(s);
        }
    }
    for(List<String> val : map.values()){

    list.add(val);
    }
     return list;
    }
    }