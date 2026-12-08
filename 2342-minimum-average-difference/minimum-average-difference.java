class Solution {
    public static int avg(int nums[]){
        long l[]=new long[nums.length];
        long r[]=new long[nums.length];
        long sum=0;
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
            l[i]=sum;
        }
        sum=0;
        for(int i=nums.length-1;i>=0;i--){
            r[i]=sum;
            sum+=nums[i];
        }
       long min=Long.MAX_VALUE;
        int idx=0;
        for(int i=0;i<nums.length-1;i++){
            long diff=Math.abs(((l[i]/(i+1))-r[i]/(nums.length-i-1)));
            if(min>diff){
                min=diff;
                idx=i;
            }
        }
       long ldif=Math.abs(l[nums.length-1]/nums.length);
        if(min>ldif){
            min=ldif;
            idx=nums.length-1;
        }
        return idx;
    }
    public int minimumAverageDifference(int[] nums) {
        return avg(nums);
    }
}