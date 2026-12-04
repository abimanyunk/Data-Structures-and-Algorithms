class Solution {
    private static final String[] SMALL = {"", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine",
            "Ten", "Eleven", "Twelve", "Thirteen", "Fourteen", "Fifteen", "Sixteen", "Seventeen", "Eighteen", "Nineteen"};
    private static final String[] TENS = {"", "", "Twenty", "Thirty", "Forty", "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"};
    public String numberToWords(int num) {
        if (num == 0) return "Zero";
        StringBuilder result = new StringBuilder();
        int[] divisors = {1_000_000_000, 1_000_000, 1_000, 1};
        String[] scales = {" Billion", " Million", " Thousand", ""};
        for (int i = 0; i < divisors.length; i++) {
            int group = num / divisors[i];
            num %= divisors[i];
            if (group == 0) continue;
            // Write each group exactly once, from highest to lowest.
            if (result.length() > 0) result.append(' ');
            result.append(say(group)).append(scales[i]);
        }
        return result.toString();
    }
    private String say(int num) {
        if (num < 20) return SMALL[num];
        if (num < 100) {
            return TENS[num / 10] + (num % 10 == 0 ? "" : " " + SMALL[num % 10]);
        }
        return SMALL[num / 100] + " Hundred" + (num % 100 == 0 ? "" : " " + say(num % 100));
    }
}
