class Solution {
    public int arraySign(int[] nums) {
        int ans=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==0){
                return 0;
            }else if(nums[i]<0){
                ans+=1;
            }

        }
        if(ans%2!=0){
            return -1;
        }
        return 1;
        
    }
}