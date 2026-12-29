class Solution {
    public List<Integer> selfDividingNumbers(int left, int right) {
        List<Integer> arr = new ArrayList<>();
        for (int i = left; i <= right; i++) {
            int num = i;
            if (num % 10 == 0) {
                continue;
            } else {
                int div = 1;
                num = i;

                boolean res = false;
                while (div <= num) {
                    int digit = num % (div * 10) / div;
                    if(digit==0){
                        res = false;
                        break;
                    }
                    if (num % digit == 0) {

                        res = true;
                    } else {
                        res = false;
                        break;
                    }
                    div = div * 10;
                }
                if (res) {
                    arr.add(num);
                }
            }
        }

        return arr;
    }
}