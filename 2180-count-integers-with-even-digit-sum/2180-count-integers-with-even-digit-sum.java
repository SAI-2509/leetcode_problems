class Solution {
    public int countEven(int num) {
       
        int t_count=0;
        for(int i=2;i<=num;i++){
            int div=1;
            int nums=i;
            int count=0;
            while(div<=nums){
                int digit=nums%(div*10)/div;//2%10 =2/10=0 count=1
                count+=digit;
                div=div*10;
            }
            if(count%2==0){
                t_count++;

            }
        }
        return t_count;
        
    }
}