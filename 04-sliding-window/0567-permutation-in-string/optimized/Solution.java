class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int width = s1.length();
        if (width > s2.length()) return false;
        int[] diff = new int[26];
        int nonzero = 0;
        for (int i = 0; i < width; i++) {
            nonzero += change(diff, s1.charAt(i) - 'a', 1);
            nonzero += change(diff, s2.charAt(i) - 'a', -1);
        }
        if (nonzero == 0) return true;
        for (int i = width; i < s2.length(); i++) {
            nonzero += change(diff, s2.charAt(i - width) - 'a', 1);
            nonzero += change(diff, s2.charAt(i) - 'a', -1);
            if (nonzero == 0) return true;
        }
        return false;
    }
    private int change(int[] diff, int index, int delta) {
        int before = diff[index] == 0 ? 0 : 1;
        diff[index] += delta;
        // Only crossing zero changes the number of mismatched letters.
        return (diff[index] == 0 ? 0 : 1) - before;
    }
}
