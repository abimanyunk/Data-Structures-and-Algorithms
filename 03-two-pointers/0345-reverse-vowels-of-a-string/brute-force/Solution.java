class Solution {
    public String reverseVowels(String s) {
        StringBuilder vowels = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            if (isVowel(s.charAt(i))) vowels.append(s.charAt(i));
        }
        StringBuilder result = new StringBuilder(s);
        int pick = vowels.length() - 1;
        for (int i = 0; i < s.length(); i++) {
            // Leave every non-vowel in its original slot.
            if (isVowel(s.charAt(i))) result.setCharAt(i, vowels.charAt(pick--));
        }
        return result.toString();
    }
    private boolean isVowel(char ch) {
        return "AEIOUaeiou".indexOf(ch) >= 0;
    }
}
