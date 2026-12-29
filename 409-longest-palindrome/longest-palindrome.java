class Solution {
    public int longestPalindrome(String s) {
        HashMap<Character,Integer> map = new HashMap<>();
        int oddmax=0;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(map.containsKey(ch)){
                map.put(ch,map.get(ch)+1);
            }
            else{
                map.put(ch,1);
            }
        }
        int size=0;
        for(char c:map.keySet()){
            if(map.get(c)%2==0){
                size+=map.get(c);
            }
            else{
                size+=map.get(c)-1;
                oddmax=1;
            }
        }
    return size+oddmax;
    }
}