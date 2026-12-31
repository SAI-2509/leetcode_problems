class Solution {
    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        Set<Integer>a=new HashSet<>();
        Set<Integer>b=new HashSet<>();
        List<List<Integer>> res=new ArrayList<>();
        for(int i=0;i<nums1.length;i++){
            int num=nums1[i];
            int count=0;
            for(int j=0;j<nums2.length;j++){
                if(nums2[j]==num){
                    count++;
                }
            }
            if(count==0){
                a.add(num);
            }
        }
        //
        for(int i=0;i<nums2.length;i++){
            int num=nums2[i];
            int count2=0;
            for(int j=0;j<nums1.length;j++){
                if(nums1[j]==num){
                    count2++;
                }
            }
            if(count2==0){
                b.add(num);
            }
        }
        List<Integer> list1 = new ArrayList<>(a);
        List<Integer> list2 = new ArrayList<>(b);
        res.add(list1);
        res.add(list2);
        return res;


        
    }
}