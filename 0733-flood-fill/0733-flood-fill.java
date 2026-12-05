class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int o=image[sr][sc];
        if(o==color){
            return image;
        }
        dfs(image,sr,sc,o,color);
        return image;
    }
    void dfs(int[][] image,int r,int c,int o,int color){
        if(r<0||c<0||r>=image.length||c>=image[0].length||image[r][c]!=o){
            return;
        }
        image[r][c]=color;
        dfs(image,r+1,c,o,color);
        dfs(image,r-1,c,o,color);
        dfs(image,r,c+1,o,color);
        dfs(image,r,c-1,o,color);
    }
}