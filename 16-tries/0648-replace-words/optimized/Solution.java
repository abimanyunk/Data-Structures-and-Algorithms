import java.util.List;
import java.util.StringJoiner;

class Solution {
    private static class Trie {
        final Trie[] children = new Trie[26];
        boolean complete;
    }
    public String replaceWords(List<String> dictionary, String sentence) {
        Trie root = new Trie();
        for (String word : dictionary) {
            Trie node = root;
            for (int i = 0; i < word.length(); i++) {
                int slot = word.charAt(i) - 'a';
                if (node.children[slot] == null) node.children[slot] = new Trie();
                node = node.children[slot];
            }
            node.complete = true;
        }
        StringJoiner result = new StringJoiner(" ");
        for (String word : sentence.split(" ")) result.add(shortest(root, word));
        return result.toString();
    }
    private String shortest(Trie node, String word) {
        for (int i = 0; i < word.length(); i++) {
            node = node.children[word.charAt(i) - 'a'];
            if (node == null) break;
            // The first terminal is the shortest stored prefix.
            if (node.complete) return word.substring(0, i + 1);
        }
        return word;
    }
}
