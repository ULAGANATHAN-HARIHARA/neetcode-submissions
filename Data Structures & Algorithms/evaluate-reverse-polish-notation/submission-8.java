class Solution {
    public int evalRPN(String[] tokens) {
      //  int ans = 0;
    Stack<Integer> stack = new Stack<>();
    for(String s : tokens){
        if(s .equals("+")){
             int a =    stack.pop() ;
     int b =    stack.pop() ;
          stack.push(b+a);
        }
        else if(s.equals("-")){
            int a =    stack.pop() ;
     int b =    stack.pop() ;
          stack.push(b-a);
        }
        else if(s.equals("*")){
        int a =    stack.pop() ;
     int b =    stack.pop() ;
          stack.push(b*a);
        }
         else if(s.equals("/")){
    int a =    stack.pop() ;
     int b =    stack.pop() ;
          stack.push(b/a);

        }
        else{
            stack.push(Integer.parseInt(s));
        }
        }
        return   stack.pop();
    }
    }

