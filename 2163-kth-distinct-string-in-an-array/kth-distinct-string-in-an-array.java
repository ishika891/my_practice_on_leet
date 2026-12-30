class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> map = new HashMap<>();
        for(int i=0;i<arr.length;i++){
            if(map.containsKey(arr[i])){
                map.put(arr[i],map.get(arr[i])+1);
            }
            else{
                map.put(arr[i],1);
            }
        }
        int id=0;
        for(String st:arr){
            if(map.get(st)==1){
                id++;
                if(id==k){return st;}
          }
        }

        return "";
    }
}