class Solution {
    public String mergeAlternately(String word1, String word2) {
        int w1=word1.length();
        int w2=word2.length();
        int l=0;
        int r=0;
        String res="";
        while(l<w1 && r<w2){
            res=res+word1.charAt(l);
            res=res+word2.charAt(r);
            l++;
            r++;
        }
        if(l<w1){
            for(int i=l;i<w1;i++){
                res=res+word1.charAt(i);
            }
        }
        if(r<w2){
            for(int i=r;i<w2;i++){
                res=res+word2.charAt(i);
            }
        }
        return res;
        
    }
}