class Solution {
    public int countSymmetricIntegers(int low, int high) {
        int count=0;
        for(int i=low;i<=high;i++){
           String s=Integer.toString(i);
           int n=s.length();
           if(n%2==0){
            int mid=n/2;
            int l_sum=0;
            int r_sum=0;
            for(int l=0;l<=mid-1;l++){
                l_sum+=s.charAt(l)-'0';

            }
            for(int r=mid;r<=n-1;r++){
                r_sum+=s.charAt(r)-'0';
            }
            if(l_sum==r_sum){
                count++;
            }
            

           }

        }
        return count;
        
    }
}