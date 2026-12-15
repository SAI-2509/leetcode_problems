class Solution {
    public int findNumbers(int[] nums) {
        int t_count=0;
        int n=nums.length;
        for(int i=0;i<n;i++){
            int div=1;
            int num=nums[i];
            int count=0;
            while(div<=num){
                int digit=num%(div*10)/div;
                count++;
                div=div*10;
            }
            if(count%2==0){
                t_count++;
            }
        }
        return t_count;
    }
}