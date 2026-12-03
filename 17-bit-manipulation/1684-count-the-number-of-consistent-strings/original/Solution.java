class Solution {
    public int countConsistentStrings(String allowed, String[] words) {
        int arr[] = new int[26];

        for(char i : allowed.toCharArray())
        {
            arr[i-'a'] = 1;
        }
        int count = 0,flag=0;
        for(String s : words)
        {
            for(int j = 0 ; j < s.length() ; j ++)
            {
                flag = 1;
                if(arr[s.charAt(j) - 'a'] == 0)
                {
                    flag = 0;
                    break;
                }
            }
            count += flag;
        }
        return count;
    }
}