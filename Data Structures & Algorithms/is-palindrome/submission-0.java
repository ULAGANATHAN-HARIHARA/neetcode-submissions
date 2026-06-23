class Solution {
    public boolean isPalindrome(String s) {
        String s1 = s.replaceAll("[^a-zA-Z0-9]", "");
String s2 = s1.toLowerCase();
        int l = 0;
        int r = s2.length()-1;
        while(l < r){
            if(s2.charAt(l) != s2.charAt(r)){
return false;
            }
            l++;
            r--;
        }
        return true;
    }
}
