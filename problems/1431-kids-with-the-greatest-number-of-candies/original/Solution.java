class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        int maxValue = 0;
        List<Boolean> output = new ArrayList<Boolean>();

        for(int kid : candies)
        {
            if(maxValue < kid)
                maxValue = kid;
        }
        for(int kid : candies)
        {
            if(kid + extraCandies >= maxValue)
                output.add(true);
            else
                output.add(false);
        }
        return output;       
    }
}