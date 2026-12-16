class Solution {
    public int kthFactor(int n, int k) {
        ArrayList<Integer>arr=new ArrayList<>();
        
        for(int i=1;i<=n/i;i++){
            if(n%i==0){
                if(i==n/i){
                    arr.add(n/i);
                }else{
                    arr.add(i);
                    arr.add(n/i);
                }
            }
        }
        Collections.sort(arr);
        if(arr.size()<k){
            return -1;
        }
        return arr.get(k-1);
        
    }
}