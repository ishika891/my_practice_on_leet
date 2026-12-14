class Solution {
    public String decodeMessage(String key, String message) {
        StringBuilder sb = new StringBuilder();
        HashMap<Character,Integer> map = new HashMap<>();
        for(int i=0;i<key.length();i++){
            char ch=key.charAt(i);
            if(!map.containsKey(ch)&&ch!=' '){
                map.put(ch,1);
                sb.append(ch);
                }

        }
        StringBuilder  ans=new StringBuilder();
        for(int i=0;i<message.length();i++){
           if(message.charAt(i)!=' '){ 
           int indx=sb.indexOf(String.valueOf(message.charAt(i)));
            ans.append((char)('a'+indx));
            }
            else{
                ans.append(" ");
            }
        }

return ans.toString();
    }}