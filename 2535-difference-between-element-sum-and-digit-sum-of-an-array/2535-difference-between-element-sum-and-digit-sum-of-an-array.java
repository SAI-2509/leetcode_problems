class Solution {
    public int differenceOfSum(int[] nums) {
        int n=nums.length;
        int ele_sum=0;
        int digit_sum=0;
        for(int i=0;i<n;i++){
            int num=nums[i];
            int div=1;
            ele_sum+=nums[i];
            while(div<=num){
                int digit=num%(div*10)/div;
                digit_sum+=digit;
                div=div*10;
            }
        }
        return ele_sum-digit_sum;
        
    }
}