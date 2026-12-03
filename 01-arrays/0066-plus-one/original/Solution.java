class Solution {
    public int[] plusOne(int[] digits) {
        int size = digits.length;
        for (int i = size - 1 ; i >= 0 ; i -= 1){
            if (digits[i] != 9){
                digits[i] += 1;
                return digits;
            }
            digits[i] = 0;
        }
        digits = new int[size+1];
        digits[0] = 1;
        return digits;      
    }
}