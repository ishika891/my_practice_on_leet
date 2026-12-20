class Solution {
    public long subArrayRanges(int[] nums) {
      
     
       long sum=0;
       for(int j=0;j<nums.length;j++){
        int min=Integer.MAX_VALUE;
        int max=Integer.MIN_VALUE;
       for(int i=j;i<nums.length;i++){
        min=Math.min(nums[i],min);
        max=Math.max(nums[i],max);
        sum+=(long)max-min;
       }  }
    return sum;
    }
}