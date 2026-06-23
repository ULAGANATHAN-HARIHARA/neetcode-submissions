class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        int [] res = new int[n]; // 0 0 00
        // 10 23 20 26
        Stack<Integer> st = new Stack<>(); 
        for(int i = 0;i<n;i++){ // i = 2  
            while(!st.empty() && temperatures[i] > temperatures[st.peek()]){ 
            // 
              int k = st.pop(); 
              res[k] = i - k ;  
            }
            st.push(i); // i  = 
        }

    return res;// 1
   // res[l] = 0;
        }
    }

