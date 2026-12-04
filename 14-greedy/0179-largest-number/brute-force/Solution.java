import java.util.ArrayList;
import java.util.List;

class Solution {
    public String largestNumber(int[] nums) {
        List<String> ordered = new ArrayList<>();
        for (int number : nums) {
            String token = Integer.toString(number);
            int index = 0;
            // Find the first token that should follow this new one.
            while (index < ordered.size()) {
                String previous = ordered.get(index);
                if ((token + previous).compareTo(previous + token) > 0) break;
                index++;
            }
            ordered.add(index, token);
        }
        return ordered.get(0).equals("0") ? "0" : String.join("", ordered);
    }
}
