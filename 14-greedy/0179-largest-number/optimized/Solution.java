import java.util.Arrays;

class Solution {
    public String largestNumber(int[] nums) {
        String[] tokens = new String[nums.length];
        for (int i = 0; i < nums.length; i++) tokens[i] = Integer.toString(nums[i]);
        Arrays.sort(tokens, this::compare);
        return tokens[0].equals("0") ? "0" : String.join("", tokens);
    }
    private int compare(String a, String b) {
        for (int i = 0; i < a.length() + b.length(); i++) {
            // Compare b+a against a+b without materializing either string.
            char ab = i < a.length() ? a.charAt(i) : b.charAt(i - a.length());
            char ba = i < b.length() ? b.charAt(i) : a.charAt(i - b.length());
            if (ab != ba) return Character.compare(ba, ab);
        }
        return 0;
    }
}
