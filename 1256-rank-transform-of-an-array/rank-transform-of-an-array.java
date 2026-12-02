class Solution {
    public int[] arrayRankTransform(int[] arr) {
        if(arr.length==0){
            return arr;
        }
        int nums[]=arr.clone();
       Arrays.sort(arr);
       HashMap<Integer,Integer> map=new HashMap<>();
       int rank=1;
       for(int i=0;i<arr.length;i++){
        if(!map.containsKey(arr[i])){
            map.put(arr[i],rank++);
        }
       }
       for(int i=0;i<nums.length;i++){
        nums[i]=map.get(nums[i]);
       }
       return nums;
    }
}