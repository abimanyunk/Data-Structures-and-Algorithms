import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

class Solution {
    public String makeLargestSpecial(String s) {
        return children(s, new int[]{0});
    }
    private String children(String text, int[] cursor) {
        List<String> blocks = new ArrayList<>();
        while (cursor[0] < text.length() && text.charAt(cursor[0]) == '1') {
            cursor[0]++;
            String inside = children(text, cursor);
            cursor[0]++; // Skip the matching zero for this block.
            blocks.add("1" + inside + "0");
        }
        blocks.sort(Comparator.reverseOrder());
        return String.join("", blocks);
    }
}
