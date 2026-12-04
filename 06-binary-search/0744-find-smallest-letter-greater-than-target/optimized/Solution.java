class Solution {
    public char nextGreatestLetter(char[] letters, char target) {
        int low = 0, high = letters.length;
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (letters[mid] <= target) low = mid + 1;
            else high = mid;
        }
        // low==length means there is no greater letter.
        return letters[low == letters.length ? 0 : low];
    }
}
