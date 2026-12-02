class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> st = new Stack<>();

        for(String str: operations){
            if(str.equals("+")){
                int t = st.pop();
                int nt = t+st.peek();
                st.push(t);
                st.push(nt);
            }
            else if(str.equals("D")){
                st.push(2*st.peek());
            }
            else if(str.equals("C")){
                st.pop();
            }
            else {
                st.push(Integer.parseInt(str));
            }
        }

        int sum=0;
        for(int num: st){
            sum+=num;
        }

        return sum;
    }
}