class Solution {
    public List<Integer> luckyNumbers(int[][] matrix) {
        List<Integer> l=new ArrayList<>();
        int m=matrix.length;
        int n=matrix[0].length;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                boolean rm=true;
                for(int k=0;k<n;k++){
                    if(matrix[i][k]<matrix[i][j]){
                        rm=false;
                        break;
                    }
                }
                boolean rma=true;
                for(int k=0;k<m;k++){
                    if(matrix[k][j]>matrix[i][j]){
                        rma=false;
                        break;
                    }
                }
            if(rm&&rma){
                l.add(matrix[i][j]);
            }
            }
        }
    return l;    
    }
}