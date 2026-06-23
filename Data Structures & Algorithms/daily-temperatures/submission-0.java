class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        int [] res = new int[n];
        Stack<Integer> st = new Stack<>();
        for(int i = 0;i<n;i++){
            while(!st.empty() && temperatures[i] > temperatures[st.peek()]){
              int k = st.pop();
              res[k] = i - k ; 
            }
            st.push(i);
        }

    return res;
   // res[l] = 0;
        }
    }

