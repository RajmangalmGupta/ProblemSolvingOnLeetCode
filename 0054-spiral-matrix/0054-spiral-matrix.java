class Solution {
    public List<Integer> spiralOrder(int[][] mat) {
        List<Integer> res = new ArrayList<>();
        int top=0;
        int bottom = mat.length-1;
        
        int left=0;
        int right = mat[0].length - 1;
        while(left<=right && top<=bottom){
            //left to right
            for(int j=left;j<=right;j++){
                res.add(mat[top][j]);
            }
            top++;
            //top to bottom
            for(int j=top;j<=bottom;j++){
                res.add(mat[j][right]);
            }
            //right to left
            right--;
            if(top<=bottom){
                for(int i=right;i>=left;i--){
                    res.add(mat[bottom][i]);
                }
                bottom--;
            }
            //bottom to top
            if(left<=right){
                for(int i=bottom;i>=top;i--){
                    res.add(mat[i][left]);
                }
                left++;
            }
        }
        return res;
    }
}