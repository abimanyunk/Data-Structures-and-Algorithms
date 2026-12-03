class Solution {
    public int appendCharacters(String s, String t) {
        int sIndex = 0, tIndex = 0, tLength = t.length(),sLength = s.length();
        while(tIndex < tLength && sIndex < sLength)
        {
            if(s.charAt(sIndex) == t.charAt(tIndex))
                tIndex += 1;
            sIndex += 1; 
        }
        return tLength - tIndex;
    }
}