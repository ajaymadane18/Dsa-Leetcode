class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer,Integer>  map= new HashMap<>();
        List<Integer> ans= new ArrayList<>();
          for(int ele:bulbs){
            map.put(ele,map.getOrDefault(ele,0)+1);
          }

          for(Map.Entry<Integer,Integer> entry:map.entrySet()){
       if(entry.getValue()%2==1){
        ans.add(entry.getKey());
       }
          }
           Collections.sort(ans);
          return ans;
    }
}
