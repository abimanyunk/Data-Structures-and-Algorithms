class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int max = 0,val = 0;
        for(int i : nums){
            if(map.containsKey(i)){
                map.put(i, map.get(i)+1);
            }
            else{
                map.put(i,1);
            }
            if(max < map.get(i)){
                max = map.get(i);
                val = i;
            }
        }
        System.out.println(map);
        return val;
    }
}