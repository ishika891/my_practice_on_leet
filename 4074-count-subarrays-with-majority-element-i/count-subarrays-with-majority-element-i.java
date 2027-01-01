class Solution {
    public int countMajoritySubarrays(int[] nums, int target) {
       int count=0;
       for(int i=0;i<nums.length;i++){
        int app=0;
        for(int j=i;j<nums.length;j++){
            if(nums[j]==target){
                app++;
            }
            else{
                app--;
            }
            if(app>0){
                count++;
            }
        }
       }
       return count;
    }
}