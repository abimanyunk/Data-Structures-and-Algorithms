class Solution {
    public boolean isPrefixAndSuffix(String str1, String str2)
    {
        if(str2.startsWith(str1) && str2.endsWith(str1))
        {
        System.out.println("Hi I am in..");

            return true;
        }
        return false;
    }
    public int countPrefixSuffixPairs(String[] words) {
        int count = 0;
        for(int i = 0 ; i < words.length ; i += 1)
        {
            for(int j = i+1 ; j < words.length ; j += 1)
            {
                if(isPrefixAndSuffix(words[i],words[j]))
                {
                    System.out.println(i +" "+ j);
                    count++;
                }
            }
        }
        return count;
    }
}