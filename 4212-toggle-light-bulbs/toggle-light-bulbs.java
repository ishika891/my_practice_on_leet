class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer ,Integer> map=new HashMap<>();
        for(int i=0;i<bulbs.size();i++){
            int a=bulbs.get(i);
            if(map.containsKey(a)){
                map.put(a,map.get(a)+1);
            }
            else{
                map.put(a,1);
            }
        }
        List<Integer> lst=new ArrayList<>();
        for(int x:map.keySet()){
            if(map.get(x)%2!=0){
                lst.add(x);
            }
        }
        lst.sort(null);
        return lst;
    }
}