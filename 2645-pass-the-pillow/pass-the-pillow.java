class Solution {
    public int passThePillow(int n, int time) {
        int c=n-1;
        int r=time/c;
        int rem=time%c;
       if(r%2==0){
        return rem+1;
       }
       else{
        return n-rem;
       }
    }
}