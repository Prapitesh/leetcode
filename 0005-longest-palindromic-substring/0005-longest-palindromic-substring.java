class Solution {
    public String longestPalindrome(String s) {
        int n=s.length();
        boolean dp[][]=new boolean[n][n];
        int s1=0;
        int m=1;
        for(int i=n-1;i>=0;i--){
            for(int j=i;j<n;j++){
                if(s.charAt(i)==s.charAt(j)){
                    if(j-i<=2){
                        dp[i][j]=true;
                    }
                    else{
                        dp[i][j]=dp[i+1][j-1];
                    }
                    if(dp[i][j]&&j-i+1>m){
                        m=j-i+1;
                        s1=i;
                    }
                }
            }
        }
        return s.substring(s1,s1+m);
    }
}