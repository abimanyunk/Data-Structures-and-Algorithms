class Solution {
    public int[] decrypt(int[] code, int k) {
        int output[] = new int[code.length];
        if(k == 0) return output;
        else if(k > 0)
        {

            for(int i = 0 ; i < code.length ; i += 1)
            {
                int j = i + 1;
                int count = 0;
                while(true)
                {
                    if(j >= code.length)
                        j = 0;
                    output[i] += code[j];
                    if(++count == k)
                        break;
                    j++;
                }
            }
        }
        else if(k < 0)
        {
            k = Math.abs(k);
            for(int i = 0 ; i < code.length ; i += 1)
            {
                int j = i - 1;
                int count = 0;
                while(true)
                {
                    if(j < 0)
                        j = code.length - 1;
                    output[i] += code[j];
                    if(++count == k)
                        break;
                    j--;
                }
            }
        }
        return output;
    }
}