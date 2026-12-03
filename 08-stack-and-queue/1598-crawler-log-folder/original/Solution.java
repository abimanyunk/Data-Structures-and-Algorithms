class Solution {
    public int minOperations(String[] logs) {
        int output = 0;
        for(int i = 0 ; i < logs.length ; i++)
        {
            if(logs[i].equals("../"))
                output -= 1;
            else if(logs[i].equals("./"))
                output += 0;
            else
                output += 1;
            if(output < 0)
                output = 0;
        }
        return output;
    }
}