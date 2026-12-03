class Solution {
    public int minAddToMakeValid(String s) {
        int open = 0;
        int mismatch = 0;

        for(int i = 0 ; i < s.length() ; i += 1)
        {
            if(s.charAt(i) == '(')
                open += 1;
            else{
                if(open > 0)
                    open -= 1;
                else
                    mismatch += 1;
            }
        }
        return open + mismatch;
    }
}