class Solution {
    public String reverseVowels(String s) {
        char[] chars = s.toCharArray();
        int left = 0, right = chars.length - 1;
        while (left < right) {
            while (left < right && !isVowel(chars[left])) left++;
            while (left < right && !isVowel(chars[right])) right--;
            if (left < right) {
                // The two endpoints are the outermost remaining vowels.
                char saved = chars[left];
                chars[left++] = chars[right];
                chars[right--] = saved;
            }
        }
        return new String(chars);
    }
    private boolean isVowel(char ch) {
        return "AEIOUaeiou".indexOf(ch) >= 0;
    }
}
