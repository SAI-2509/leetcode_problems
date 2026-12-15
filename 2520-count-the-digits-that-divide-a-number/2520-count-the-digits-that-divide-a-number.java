class Solution {
    public int countDigits(int num) {
        int div=1;
        int count=0;
        while(div<=num){
            int digit=num%(div*10)/div;
            if(num%digit==0) count++;
            div=div*10;
        }
        return count;
        
    }
}