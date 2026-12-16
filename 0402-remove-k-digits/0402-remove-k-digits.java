class Solution {
    public String removeKdigits(String num, int k) {
        if(k >= num.length()){
            return "0";
        }

        Stack<Character> st = new Stack<>();
        st.add(num.charAt(0));
        for(int i = 1;i<num.length();i++){
            char ch = num.charAt(i);
            while(!st.isEmpty() && k > 0 && ch < st.peek()){
                st.pop();
                k--;
            }
            st.push(ch);
        }

        while(k>0){
            st.pop();
            k--;
        }

        StringBuilder res = new StringBuilder();
        
        while(!st.isEmpty()){
            res.append(st.pop());
        }

        String ans = res.reverse().toString();

        int j= 0;
        while(j < ans.length() && ans.charAt(j) == '0'){
            j++;
        }

        String output = ans.substring(j);
        if(output.length() == 0){
            return "0";
        }

        return output;

    }
}