class Solution {
    public boolean isValid(String s) {
        Deque<Character> st=new ArrayDeque<>();
        int n=s.length();
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            if(ch=='{'||ch=='('||ch=='['){
                st.push(ch);
            }
            else
            {
                if(st.isEmpty()){
                    return false;
                }
                else if((ch==')'&&st.peek()=='(')||(ch==']'&&st.peek()=='[')||(ch=='}'&&st.peek()=='{')){
                    st.pop();
                }
                else{
                    return false;
                }
            }
        }
    return st.isEmpty();
    }
}