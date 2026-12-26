class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer>res=new ArrayList<Integer>();
        for(int i=0;i<bulbs.size();i++){
            Integer n=bulbs.get(i);
            
            if(res.contains(n)){
                res.remove(n);
            }else{
                res.add(n);
            }
        }
        Collections.sort(res);
        return res;
    }
}