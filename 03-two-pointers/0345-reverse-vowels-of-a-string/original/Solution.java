class Solution {
    static String swap(String str, int i, int j)
    {
        StringBuilder sb = new StringBuilder(str);
        sb.setCharAt(i, str.charAt(j));
        sb.setCharAt(j, str.charAt(i));
        return sb.toString();
    }
    public String reverseVowels(String s) {
        String output = s;
        int firstIndex = 0, lastIndex = s.length()-1,i = 0;
        while(firstIndex < lastIndex)
        {
           if(s.charAt(firstIndex) == 'A' || s.charAt(firstIndex) == 'E' || s.charAt(firstIndex) == 'I' || s.charAt(firstIndex) == 'O' || s.charAt(firstIndex) == 'U' || s.charAt(firstIndex) == 'a' || s.charAt(firstIndex) == 'e' || s.charAt(firstIndex) == 'i' || s.charAt(firstIndex) == 'o' || s.charAt(firstIndex) == 'u')
           {
                if(s.charAt(lastIndex) == 'A' || s.charAt(lastIndex) == 'E' || s.charAt(lastIndex) == 'I' || s.charAt(lastIndex) == 'O' || s.charAt(lastIndex) == 'U' || s.charAt(lastIndex) == 'a' || s.charAt(lastIndex) == 'e' || s.charAt(lastIndex) == 'i' || s.charAt(lastIndex) == 'o' || s.charAt(lastIndex) == 'u')
                {
                    output = swap(output,firstIndex, lastIndex);
                    firstIndex++;
                    lastIndex--;
                }
                else
                   lastIndex--;
                
           }
           else
             firstIndex++;
           
        }
        return output;
    }
}