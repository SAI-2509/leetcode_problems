class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
      ArrayList<Integer>arr=new ArrayList<>();
      int n=matrix.length;
      int m=matrix[0].length;
      int minr=0;
      int maxr=n-1;
      int minc=0;
      int maxc=m-1,count=0,total=n*m;
      while(count<total){
        for(int i=minc;i<=maxc && count<total;i++){
            arr.add(matrix[minr][i]);
            count++;
        }
        minr++;
        for(int j=minr;j<=maxr && count<total;j++){
            arr.add(matrix[j][maxc]);
            count++;
        }
        maxc--;
        for(int k=maxc;k>=minc && count<total;k--){
            arr.add(matrix[maxr][k]);
            count++;
        }
        maxr--;
        for(int l=maxr;l>=minr && count<total;l--){
            arr.add(matrix[l][minc]);
            count++;
        }
        minc++;
      }

       return arr;
    }
}