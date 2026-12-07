class Solution {
    public int minimumBuckets(String hamsters) {
   char nums[]=hamsters.toCharArray();
   int count=0;
   for(int i=0;i<hamsters.length();i++){
    if(nums[i]=='H'){
        if(i>0&&nums[i-1]=='B'){
            continue;
        }
        if(i+1<hamsters.length()&&nums[i+1]=='.'){
            nums[i+1]='B';
            count++;
        }
        else if(i>0&&nums[i-1]=='.'){
            nums[i-1]='B';
            count++;
        }
        else {
            return -1;
        }
    }
   }
   return count;
    }
}