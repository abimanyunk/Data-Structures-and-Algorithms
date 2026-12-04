import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {
    public List<Integer> lexicalOrder(int n) {
        String[] text = new String[n];
        for (int i = 0; i < n; i++) text[i] = Integer.toString(i + 1);
        // Sorting as text gives dictionary order immediately.
        Arrays.sort(text);
        List<Integer> result = new ArrayList<>(n);
        for (String number : text) result.add(Integer.parseInt(number));
        return result;
    }
}
