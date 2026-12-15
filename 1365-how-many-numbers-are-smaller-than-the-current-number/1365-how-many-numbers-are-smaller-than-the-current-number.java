class Solution {
    public int[] smallerNumbersThanCurrent(int[] nums) {
        int n=nums.length;
        int[] arr=new int[nums.length];
        for(int i=0;i<n;i++){
            int num=nums[i];
            for(int j=0;j<n;j++){
                if(nums[j]<num){
                    arr[i]+=1;
                }
            }
        }
        return arr;
        
    }
}