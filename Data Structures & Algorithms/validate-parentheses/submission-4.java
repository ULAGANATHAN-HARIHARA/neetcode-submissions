class Solution {
    public boolean isValid(String s) {
     Stack<Character> stack = new Stack<>(); 
     if(s.length() < 2)return false;  
     for(char c : s.toCharArray()){
        if(c == '(' || c == '{' || c == '['){
            stack.push(c);
        }
        else{ //if(!stack.empty() && c == ')' || c == '}' || c == ']'){
       // char p = stack.peek();
        if(!stack.empty() &&( stack.peek() == '(' && c == ')' || stack.peek() == '{'  && c == '}' || stack.peek() == '['&& c == ']')){
            stack.pop();
        }
        else{
            return false;
        }
        }
     }
     return stack.empty();


    }

}
