import java.math.BigInteger;

class Solution {
    public int[] plusOne(int[] digits) {
        StringBuilder text = new StringBuilder();
        for (int digit : digits) text.append(digit);
        // BigInteger preserves all decimal places, even beyond Java long.
        String incremented = new BigInteger(text.toString()).add(BigInteger.ONE).toString();
        int[] result = new int[incremented.length()];
        for (int i = 0; i < result.length; i++) result[i] = incremented.charAt(i) - '0';
        return result;
    }
}
