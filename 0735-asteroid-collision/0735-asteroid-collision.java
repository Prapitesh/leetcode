class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> st=new Stack<>();
        for(int a:asteroids){
            while(!st.isEmpty()&&a<0&&st.peek()>0){
                if(Math.abs(a)>st.peek()){
                    st.pop();
                }
                else if(Math.abs(a)==st.peek()){
                    st.pop();
                    a=0;
                    break;
                }
                else{
                    a=0;
                    break;
                }
            }
            if(a!=0){
            st.push(a);
            }
        }
    int r[]=new int[st.size()];
    for(int i=0;i<st.size();i++){
        r[i]=st.get(i);
    }
    return r; 
    }
}