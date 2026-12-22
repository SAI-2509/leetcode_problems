class Solution {
    public int numberOfMatches(int n) {
        int sum=0;
        int team=0;
        boolean even=true;
        while(n!=1){
            // if(n%2!=0){
            // sum+=(n)/2;
            // n=(n+1)/2;
            // }else{
            //     sum+=n/2;
            //     n=n/2;
            // }
            sum=sum+(n/2);
            n=(1+n)/2;

        }
        return sum;
        
    }
}