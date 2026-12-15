class Solution {
    public int sumOfTheDigitsOfHarshadNumber(int x) {
        int div=1;
        int sum=0;
        while(div<=x){
            int digit=x%(div*10)/div;
            sum+=digit;
            div=div*10;
        }
        if(x%sum==0){
            return sum;
        }
        return -1;
        
    }
}