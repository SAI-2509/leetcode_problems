class Solution {
    public int maximum69Number (int num) {
        int div=1;
        int sum=0;
        while(div<=num){
            int digit=num%(div*10)/div;
            if(digit==6){
                sum=3*div;
            }
            div=div*10;
        }
        return num+sum;
    }
}