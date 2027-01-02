class Solution {
    public List<Integer> majorityElement(int[] nums) {
        List<Integer>res=new ArrayList<>();
        int n = nums.length;
        int count = 0;
        int num = nums[0];
        Arrays.sort(nums);
     
        for (int i = 0; i < n; i++) {
            if (num == nums[i]) {
                count++;
            } else {
                num = nums[i];
                count = 1;
            }
            if (count > n / 3 && !res.contains(num)) {
               res.add(num);
            }
        }
        return res;

    }
}