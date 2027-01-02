class Solution {
    public int majorityElement(int[] nums) {
        int n=nums.length;
        int count=0;
        int num=nums[0];
        Arrays.sort(nums);
        int maj=0;
        for(int i=0;i<n;i++){
           if(num==nums[i]){
            count++;
           }else{
            num=nums[i];
            count=1;
           }
           if(count>n/2){
            maj=num;
           }



        }
        
        return maj;
    }
}