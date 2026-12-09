class Solution {
    public int minCostToMoveChips(int[] position) {
        int e=0;
        int o=0;
        int n=position.length;
        for(int i=0;i<n;i++){
            if(position[i]%2==1){
                o++;
            }
            else{
                e++;
            }
        }
    return Math.min(o,e);
    }
}