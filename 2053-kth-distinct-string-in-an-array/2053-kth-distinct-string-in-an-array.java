class Solution {
    public String kthDistinct(String[] arr, int k) {
        List<String>res=new ArrayList();
        for(int i=0;i<arr.length;i++){
            String str=arr[i];
            int count=0;
            for(int j=0;j<arr.length;j++){
                if(str.equals(arr[j])){
                    count++;
                }

            }
            if(count==1){
                res.add(str);
            }
        }
        if(res.size()>=k){
            return res.get(k-1);
        }
        return "";
        
    }
}