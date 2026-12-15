class Solution {
    public int getLucky(String s, int k) {
        int div=1;
        String num="";
        int len=s.length();
        int sum=0;
        for(int i=0;i<len;i++){
            int val=s.charAt(i)-'a'+1;
            sum+=(val%10)+(val/10);
         
        }
        k--;
        
        
        while(k>0){
            int n=sum;
    
            div=1;
            sum=0;
            while(div<=n){
                sum+=n%(div*10)/div;
                div=div*10;
            }
            k--;
            n=sum;

        }
        return sum;
    }
}