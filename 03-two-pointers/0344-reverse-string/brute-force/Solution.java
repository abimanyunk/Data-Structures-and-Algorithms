class Solution {
    public void reverseString(char[] s) {
        char[] original = s.clone();
        // Read from the untouched copy while filling the original from the opposite end.
        for (int i = 0; i < original.length; i++) s[s.length - 1 - i] = original[i];
    }
}
