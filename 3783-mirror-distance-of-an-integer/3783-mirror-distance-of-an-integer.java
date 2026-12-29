class Solution {
    public int mirrorDistance(int n) {
        int div=1;
        int res=0;
        while(div<=n){
            int digits=n%(div*10)/div;
            res=res*10+digits;
            div=div*10;
        }
        return Math.abs(n-res);
    }
}