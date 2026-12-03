class Solution {
    public String mergeAlternately(String word1, String word2) {
        int i,j;
        String merged = "";
        int word1_length = word1.length();
        int word2_length = word2.length();

        for(i = 0,j = 0;i < word1_length || j < word2_length;i++,j++)
        {
            if(i < word1_length)
                merged += word1.charAt(i);
            if(j < word2_length)
                merged += word2.charAt(j);
        }     
        return merged;   
    }
}