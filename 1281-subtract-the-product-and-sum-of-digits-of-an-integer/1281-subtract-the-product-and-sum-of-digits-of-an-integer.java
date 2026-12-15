class Solution {
    public int subtractProductAndSum(int n) {
        int div=1;
        int sum=0;
        int mult=1;
        while(div<=n){
            int digit=(n%(div*10)/div);
            sum+=digit;
            mult*=digit;
            div=div*10;
        }
        return mult-sum;
        
    }
}