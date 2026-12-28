class Solution {
    public boolean canPlaceFlowers(int[] flowerbed, int n) {
        if(n==0){
            return true;
        }
        int count=0;
        if(flowerbed.length==1){
            if(flowerbed[0]==0 && n==1){
                return true;
            }
        }
   
        if(flowerbed[0]==0 && flowerbed[1]==0){
            count++;
            flowerbed[0]=1;
        }
       
            for(int j=1;j<flowerbed.length-1;j++){
                if(flowerbed[j-1]==0 && flowerbed[j+1]==0 && flowerbed[j]==0){
                    flowerbed[j]=1;
                    count++;
                }

            }
        if(count<n){
            if(flowerbed[flowerbed.length-1]==0 && flowerbed[flowerbed.length-2]==0){
            count++;
        }
        }
        if(count>=n){
            return true;
        }
        
    
        
        return false;
        
    }
}