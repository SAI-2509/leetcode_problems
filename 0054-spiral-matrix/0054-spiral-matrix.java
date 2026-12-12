class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        
        int r=matrix.length;
        int c=matrix[0].length;
        List<Integer> result=new ArrayList<>();
        int top=0;
        int left=0;
        int right=c-1;
        int bottom=r-1;

        while(top<=bottom && left<=right){
        for(int i=left;i<=right;i++){
            result.add(matrix[top][i]);
            //left->right
        }
        top++;
        for(int i=top;i<=bottom;i++){
            result.add(matrix[i][right]);
            //top->bottom
        }
        right--;
        if(top<=bottom){
        for(int i=right;i>=left;i--){
            result.add(matrix[bottom][i]);
            //right->left
        } 
        bottom--;
        }

        if(left<=right){
        for(int i=bottom;i>=top;i--){
            result.add(matrix[i][left]);
        }
        left++;
        }
        }


       
        
       return result;
    }
}