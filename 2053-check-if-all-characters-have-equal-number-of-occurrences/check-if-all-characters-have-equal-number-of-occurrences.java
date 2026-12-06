class Solution {
    public boolean areOccurrencesEqual(String s) {
        int max=0;
HashMap<Character,Integer> map=new HashMap<>();
for(int i=0;i<s.length();i++){
    if(map.containsKey(s.charAt(i))){
        map.put(s.charAt(i),map.get(s.charAt(i))+1);
    }
    else{
        map.put(s.charAt(i),1);

    }
    max=Math.max(map.get(s.charAt(i)),max);
}    

for(char i:map.keySet()){
    if(max!=map.get(i)){
        return false;
    }
}
return true;
    }
}