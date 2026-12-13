class Solution {
    public String replaceDigits(String s) {
   Stack<Character> st=new Stack<>();
   for(int i=0;i<s.length();i++){
    if(i%2==0){
        st.push(s.charAt(i));
    }
    else{
        int a=Integer.parseInt(s.charAt(i)+"");
        st.push((char)(st.peek()+a));
    }
   }
 StringBuilder sb=new StringBuilder();
 for(char k:st){
    sb.append(k);
 }
 return sb.toString();
    }
}