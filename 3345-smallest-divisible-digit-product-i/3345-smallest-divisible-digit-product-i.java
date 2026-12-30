class Solution {
    public int smallestNumber(int n, int t) {
        int div=1;
        int pro=1;
        int num=n;
        for(int i=n-1;i<100;i++){
            div=1;
            pro=1;
            num=i+1;
            while(div<=num){
            int digit=num%(div*10)/div;
            pro=pro*digit;
            div=div*10;

        }
        if(pro%t==0){
            return num;
        }

        }
        
      
       return num; 
        
    }
    
}