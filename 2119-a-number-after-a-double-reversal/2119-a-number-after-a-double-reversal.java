class Solution {
    public boolean isSameAfterReversals(int num) {
        int div=1;
        int rev1=0;
        int rev2=0;
        while(div<=num){
            int digit=num%(div*10)/div;
            rev1=rev1*10+digit;
            div=div*10;
        }
        int num2=rev1;
        div=1;
        while(div<=num2){
            int digit=num2%(div*10)/div;
            rev2=rev2*10+digit;
            div=div*10;
        }
        return num==rev2;

        
    }
}