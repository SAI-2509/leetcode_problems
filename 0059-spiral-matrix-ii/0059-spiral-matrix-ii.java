class Solution {
    public int[][] generateMatrix(int n) {
      int[][] matrix=new int[n][n];
     
      int minr=0;
      int maxr=n-1;
      int minc=0;
      int num=1;
      int maxc=n-1,count=0,total=n*n;
      while(count<total){
        for(int i=minc;i<=maxc && count<total;i++){
            matrix[minr][i]=num++;
            count++;
        }
        minr++;
        for(int j=minr;j<=maxr && count<total;j++){
            matrix[j][maxc]=num++;
            count++;
        }
        maxc--;
        for(int k=maxc;k>=minc && count<total;k--){
            matrix[maxr][k]=num++;
            count++;
        }
        maxr--;
        for(int l=maxr;l>=minr && count<total;l--){
            matrix[l][minc]=num++;
            count++;
        }
        minc++;
      }

       return matrix;
    }
}