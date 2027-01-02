class Solution {
    public int secondHighest(String s) {
        char[] arr=s.toCharArray();
        int n=arr.length;
        int fmax=-1;
        int smax=-1;
       
        for(int i=0;i<n;i++){
            char num=arr[i];
            if(num>='0' && num<='9'){
                int num1=num-'0';
                if(num1>fmax){
                    smax=fmax;
                    fmax=num1;
                }else if(num1>smax && num1!=fmax){
                    smax=num1;
                }
                
            }
        }
      
        return smax;
    }
}