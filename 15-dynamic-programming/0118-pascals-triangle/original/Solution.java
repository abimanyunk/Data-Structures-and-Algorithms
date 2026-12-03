class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> list = new ArrayList<>();
       
        if(numRows > 0)
        {
            List<Integer> l = new ArrayList<>();
            l.add(1);
            list.add(l);
            
            for(int i = 1 ; i < numRows ; i += 1)
            {
                List<Integer> temp = new ArrayList<>();
                temp.add(1);
                
                List<Integer> dummy = list.get(i-1);
                
                for(int j = 1;j < i;j++)
                {
                    
                    int val = dummy.get(j - 1) + dummy.get(j);
                    temp.add(val);
                }
                temp.add(1);
                list.add(temp);
            }
        }
        return list;
    }
}