class Solution {
    public int minDeletion(String s, int k) {
    int nums[]=new int[26];
    for(int i=0;i<s.length();i++){
        int a=(int)(s.charAt(i)-'a');
        nums[a]++;
    }
    int sum=0;
    Arrays.sort(nums);
    for(int i=0;i<nums.length-k;i++){
        sum+=nums[i];
    }
    return sum;
    }
}