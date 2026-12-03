class Solution {
    public int countCompleteDayPairs(int[] hours) {
        int output = 0;
        for(int i = 0 ; i < hours.length ; i++)
        {
            for(int j = 0 ; j < hours.length ; j++)
            {
                if(((hours[i] + hours[j]) % 24 == 0) && i < j)
                {
                    output += 1;
                }
            }
        }
        return output;
    }
}