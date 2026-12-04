import java.util.List;
import java.util.StringJoiner;

class Solution {
    public String replaceWords(List<String> dictionary, String sentence) {
        StringJoiner result = new StringJoiner(" ");
        for (String word : sentence.split(" ")) {
            String best = word;
            for (String root : dictionary) {
                // The candidate must be both shorter and at the start of the word.
                if (root.length() < best.length() && word.startsWith(root)) best = root;
            }
            result.add(best);
        }
        return result.toString();
    }
}
