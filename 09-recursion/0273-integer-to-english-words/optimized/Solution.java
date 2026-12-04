import java.util.StringJoiner;

class Solution {
    private static final String[] SMALL = {"", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine",
            "Ten", "Eleven", "Twelve", "Thirteen", "Fourteen", "Fifteen", "Sixteen", "Seventeen", "Eighteen", "Nineteen"};
    private static final String[] TENS = {"", "", "Twenty", "Thirty", "Forty", "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"};
    private static final String[] SCALES = {"", "Thousand", "Million", "Billion"};
    public String numberToWords(int num) {
        if (num == 0) return "Zero";
        int[] groups = new int[SCALES.length];
        for (int i = 0; num != 0; i++, num /= 1000) groups[i] = num % 1000;
        StringJoiner words = new StringJoiner(" ");
        for (int i = groups.length - 1; i >= 0; i--) {
            int group = groups[i];
            if (group == 0) continue;
            if (group >= 100) {
                words.add(SMALL[group / 100]).add("Hundred");
                group %= 100;
            }
            // Handle teens before the general tens-and-ones rule.
            if (group >= 20) {
                words.add(TENS[group / 10]);
                group %= 10;
            }
            if (group > 0) words.add(SMALL[group]);
            if (i > 0) words.add(SCALES[i]);
        }
        return words.toString();
    }
}
