class Solution {
    public boolean isAnagram(String s, String t) {
      if(s.length() != s.length())return false;
      int [] arr  = new int[26];
      //boolean ans = false;
       for(char c: s.toCharArray()){
        arr[c - 'a']++;
      }
        for(char c: t.toCharArray()){
            arr[c - 'a']--;
            //ans = true;
        }
         //   break;
            for(int k :arr){
               if(k != 0) return false;
            }
        

    
      return true;
          }
}
