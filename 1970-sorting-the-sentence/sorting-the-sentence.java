class Solution {
    public String sortSentence(String s) {
        String  nums[]=s.split("\\s+");
        String ans[]=new String[nums.length];
    
        for(int i=0;i<nums.length;i++){
           int idx=nums[i].length()-1;
           ans[(int)(nums[i].charAt(idx)-'0')-1]=nums[i].substring(0,nums[i].length()-1);

        }
       
      return String.join(" ",ans);
    }
}