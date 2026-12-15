class Solution {
    public int countDistinctIntegers(int[] nums) {
      HashMap<Integer,Integer> map= new HashMap<>();
      for(int i=0;i<nums.length;i++){
        if(!map.containsKey(nums[i])){
            map.put(nums[i],1);}
            int x=nums[i];
            int num=0;
            while(x!=0){
                num=num*10+x%10;
                x/=10;
            }
            if(!map.containsKey(num)){
                map.put(num,1);
            }
        
      }
      return map.size();
          }
}