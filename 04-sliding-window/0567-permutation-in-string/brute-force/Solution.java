import java.util.Arrays;

class Solution {
    public boolean checkInclusion(String s1, String s2) {
        char[] target = s1.toCharArray();
        Arrays.sort(target);
        for (int i = 0; i + target.length <= s2.length(); i++) {
            // A sorted window is the canonical spelling of its multiset.
            char[] candidate = s2.substring(i, i + target.length).toCharArray();
            Arrays.sort(candidate);
            if (Arrays.equals(target, candidate)) return true;
        }
        return false;
    }
}
