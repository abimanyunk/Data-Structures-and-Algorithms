class Solution {
    public int findComplement(int num) {
        String binaryString = Integer.toBinaryString(num);
        String finalString = "";
        for(int i = 0 ; i < binaryString.length() ; i++)
        {
            finalString += (binaryString.charAt(i) == '1')?"0":"1";
        }
        System.out.println(finalString);
        return Integer.parseInt(finalString,2);
    }
}
//0 1 2