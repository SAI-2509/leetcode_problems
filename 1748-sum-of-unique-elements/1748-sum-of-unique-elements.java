class Solution {
    public int sumOfUnique(int[] nums) {
        ArrayList<Integer>res=new ArrayList<>();
       
        for(int i=0;i<nums.length;i++){
            int n=nums[i];
             int count=0;
            for(int j=0;j<nums.length;j++){
                if(n==nums[j]){
                    count++;
                }
            }
            if(count==1){
                res.add(n);
            }
        }
        int res_c=0;
        for(int x:res){
            res_c+=x;
        }
        return res_c;
        
    }
}