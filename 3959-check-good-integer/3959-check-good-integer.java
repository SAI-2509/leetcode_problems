class Solution {
    public boolean checkGoodInteger(int n) {
        int sum=0;
        int square=0;
        while(n>0){
            int digit=n%10;
            sum+=digit;
            square+=digit*digit;
            n/=10;
        }
        return square-sum>=50;
    }
}