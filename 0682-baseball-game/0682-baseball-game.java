class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer>st=new Stack<>();
        int n=operations.length;
        int sum=0;
        int index=-1;
        for(int i=0;i<n;i++){
           if(operations[i].charAt(0)=='C'){
            int ele=st.pop();
            index--;
           }else if(operations[i].charAt(0)=='D'){
            int ele=st.peek();
            st.push(ele+ele);
            index++;
           }else if(operations[i].charAt(0)=='+'){
            int num1=st.pop();
            int num2=st.pop();
            sum=num1+num2;
            st.push(num2);
            st.push(num1);
            st.push(sum);
            index++;
           }else{
            int num=Integer.parseInt(operations[i]);
            index++;
            st.push(num);
        }
    }
    int result_sum=0;
        while(index!=-1){
            result_sum+=st.pop();
            index--;
        }
     return result_sum;
}
 
}