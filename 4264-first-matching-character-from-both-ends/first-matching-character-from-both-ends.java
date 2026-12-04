class Solution {
    public int firstMatchingIndex(String s) {
        int index=-1;
        for(int i=0;i<=s.length()/2;i++){
            if(s.charAt(i)==s.charAt(s.length()-1-i)){index=i;
                                                     break;}
        }
        return index;
    }
}