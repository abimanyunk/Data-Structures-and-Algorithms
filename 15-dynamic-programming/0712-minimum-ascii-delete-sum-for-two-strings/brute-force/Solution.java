class Solution {
    public int minimumDeleteSum(String s1, String s2) {
        return cost(s1, s2, 0, 0);
    }
    private int cost(String a, String b, int i, int j) {
        if (i == a.length()) return suffixCost(b, j);
        if (j == b.length()) return suffixCost(a, i);
        if (a.charAt(i) == b.charAt(j)) return cost(a, b, i + 1, j + 1);
        // Either remove the left character or remove the right character.
        return Math.min(a.charAt(i) + cost(a, b, i + 1, j),
                        b.charAt(j) + cost(a, b, i, j + 1));
    }
    private int suffixCost(String text, int start) {
        int sum = 0;
        for (int i = start; i < text.length(); i++) sum += text.charAt(i);
        return sum;
    }
}
