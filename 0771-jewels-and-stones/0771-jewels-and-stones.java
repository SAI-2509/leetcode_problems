class Solution {
    public int numJewelsInStones(String jewels, String stones) {
        int n=jewels.length();
        int m=stones.length();
        int count=0;
        for(int i=0;i<n;i++){
            char jewel=jewels.charAt(i);
            for(int j=0;j<m;j++){
                if(stones.charAt(j)==jewel){
                    count++;
                }
            }
        }
        return count;

        
    }
}