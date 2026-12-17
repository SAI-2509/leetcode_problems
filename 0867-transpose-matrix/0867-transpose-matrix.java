class Solution {
    public int[][] transpose(int[][] matrix) {
        int n=matrix.length;
        int m=matrix[0].length;
        int[][] result=new int[m][n];

        for(int i=0;i<=n-1;i++){
            for(int j=0;j<=m-1;j++){
                result[j][i]=matrix[i][j];
            }
        }
        return result;
        
    }
}