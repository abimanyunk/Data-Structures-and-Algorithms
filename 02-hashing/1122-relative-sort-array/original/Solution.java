class Solution {
    public int[] relativeSortArray(int[] arr1, int[] arr2) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int result[] = new int[arr1.length];
        for(int i : arr1)
        {
            map.merge(i,1,Integer::sum);
        }
        int last = 0;
        for(int i : arr2)
        {
            int val = map.get(i);
            int max = last + val;
            while(last < max)
            {
                result[last++] = i;
            }
            map.remove(i);
        }
        List<Integer> list = new ArrayList<>(map.keySet());
        Collections.sort(list);
        
        for(int i : list)
        {
            int val = map.get(i);
            while(val > 0)
            {
                result[last++] = i;
                val -= 1;
            }
        }
        return result;
    }
}