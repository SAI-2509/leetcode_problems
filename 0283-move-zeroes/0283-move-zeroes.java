class Solution {
    public void moveZeroes(int[] nums) {
        int n=nums.length;
        int i=0;
        int j=i+1;
        // 0 1 i j
        //1 0 j i
        while(j<n){
            if(nums[i]==0){
                if(nums[j]!=0){
                    int temp=nums[i];
                    nums[i]=nums[j];
                    nums[j]=temp;
                    i++;
                }
                
            
            }
            j++;
            if(nums[i]!=0){
                i++;
            }
        }
        
    }
}