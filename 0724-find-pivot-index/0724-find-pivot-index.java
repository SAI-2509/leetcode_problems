class Solution {
    public int pivotIndex(int[] nums) {
        int n=nums.length;
        int[] prefix=new int[n];
        int[] suffix=new int[n];
        int prefix_sum=0;
        int suffix_sum=0;
        for(int p=0;p<n;p++){
            
            prefix[p]=prefix_sum;
            prefix_sum+=nums[p];
        }
        for(int i=n-1;i>=0;i--){
            
            suffix[i]=suffix_sum;
            suffix_sum+=nums[i];
        }
        for(int i=0;i<n;i++){
            if(prefix[i]==suffix[i]){
                return i;
            }
        }
        return -1;
    }
}