class Solution {
    public int secondHighest(String s) {
    HashMap<Integer,Integer> map= new HashMap<>();
    int max=0;
    for(int i=0;i<s.length();i++){
        char ch=s.charAt(i);
        if(ch>='0'&&ch<='9'){
            int a=(int)(ch-'0');
            max=Math.max(a,max);
            if(map.containsKey(a)){
                map.put(a,map.get(a)+1);
            }
            else{
                map.put(a,1);
            }
        }
    }
    if(map.size()<=1){return -1;}
    int smax=Integer.MIN_VALUE;
    for(Integer x:map.keySet()){
        if(max!=x){
            smax=Math.max(smax,x);
        }
    }
    return smax;
        }
}