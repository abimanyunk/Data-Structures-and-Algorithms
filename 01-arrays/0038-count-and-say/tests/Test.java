import java.util.regex.Matcher;
import java.util.regex.Pattern;

class Test {
    public static void main(String[] args) {
        String[] known = {"1", "11", "21", "1211", "111221", "312211", "13112221"};
        for (int i = 0; i < known.length; i++) {
            check(i + 1, known[i]);
        }
        Pattern runs = Pattern.compile("(\\d)\\1*");
        String expected = "1";
        for (int n = 1; n <= 30; n++) {
            check(n, expected);
            Matcher match = runs.matcher(expected);
            StringBuilder next = new StringBuilder();
            while (match.find()) {
                next.append(match.group().length()).append(match.group(1));
            }
            expected = next.toString();
        }
        System.out.println("37 tests passed");
    }

    private static void check(int n, String expected) {
        String actual = new Solution().countAndSay(n);
        if (!expected.equals(actual)) {
            throw new AssertionError("Unexpected term for n = " + n);
        }
    }
}
