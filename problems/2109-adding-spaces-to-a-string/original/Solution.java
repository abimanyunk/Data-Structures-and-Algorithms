class Solution {
    public String addSpaces(String s, int[] spaces) {
        StringBuilder output = new StringBuilder(s);
        int count = 0;
        for(int i = 1 ; i <= spaces.length ; i += 1)
        {
            output.insert(spaces[i-1]," ");
            if(i < spaces.length)
            {
                spaces[i] += ++count;
                System.out.println(spaces[i]);
            }
        }
        return output.toString();
    }
}