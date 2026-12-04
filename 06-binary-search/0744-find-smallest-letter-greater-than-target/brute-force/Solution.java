class Solution {
    public char nextGreatestLetter(char[] letters, char target) {
        for (char value : letters) {
            // Sorted order makes the first legal value the smallest one.
            if (value > target) return value;
        }
        return letters[0];
    }
}
