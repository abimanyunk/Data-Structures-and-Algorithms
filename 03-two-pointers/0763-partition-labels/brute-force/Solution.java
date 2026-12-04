import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> partitionLabels(String s) {
        List<Integer> sizes = new ArrayList<>();
        for (int start = 0; start < s.length();) {
            int end = start;
            for (int i = start; i <= end; i++) {
                // Re-scan to locate the last copy whenever a letter is encountered.
                end = Math.max(end, s.lastIndexOf(s.charAt(i)));
            }
            sizes.add(end - start + 1);
            start = end + 1;
        }
        return sizes;
    }
}
