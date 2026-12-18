class Solution {
    public int countValidPrefixes(String s) {
       int x=0;
       int y=0;
       int count=0;
       for(int i=0;i<s.length();i++){
        if(s.charAt(i)=='0'){x++;}
        else{y++;}
        if(Math.abs(x-y)<=1){
           count++;
        }
       }
       return count;
    }
}