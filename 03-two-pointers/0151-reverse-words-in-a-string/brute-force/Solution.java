class Solution {
    public String reverseWords(String s) {
        String[] words = s.trim().split(" +");
        String output = "";
        // Add complete words in reverse order, preserving their letters.
        for (int i = words.length - 1; i >= 0; i--) {
            output += (output.isEmpty() ? "" : " ") + words[i];
        }
        return output;
    }
}
