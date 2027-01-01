class Solution {
    public String reverseVowels(String s) {
        int n=s.length();
        List<Character>arr=new ArrayList<>();
        StringBuilder sb = new StringBuilder(s);
        arr.add('a');
        arr.add('e');
        arr.add('i');
        arr.add('o');
        arr.add('u');
        arr.add('A');
        arr.add('E');
        arr.add('I');
        arr.add('O');
        arr.add('U');
        int l=0;
        int r=n-1;
        while(l<r){
            Character l1=sb.charAt(l);
            Character r1=sb.charAt(r);
            if(arr.contains(l1) && arr.contains(r1)){
                Character swap=sb.charAt(l);
                sb.setCharAt(l,r1);
                sb.setCharAt(r,l1);
                l++;
                r--;
            }else if(arr.contains(l1)){
                r--;
            }else{
                l++;
            }
    }
    return sb.toString();
}
}