class Solution {
    public int passThePillow(int n, int time) {
        int pillow=1,person=1;
        for(int i=1;i<=time;i++){
            if(person==1){
                pillow=1;
            }
            if(person==n){
                pillow=-1;
            }
            person+=pillow;
        }
        return person;
    }
}