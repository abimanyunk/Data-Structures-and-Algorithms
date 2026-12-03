import java.nio.file.Files;
import java.nio.file.Path;

class Test {
    public static void main(String[] args) throws Exception {
        int count = 0;
        for (String line : Files.readAllLines(Path.of("tests/cases.txt"))) {
            if (line.isBlank() || line.startsWith("#")) {
                continue;
            }
            String[] fields = line.split("\\s+");
            check(fields[0], fields[1], fields[2]);
            count++;
        }
        check("9".repeat(100), "1", "1" + "0".repeat(100));
        count++;
        for (int a = 0; a < 100; a++) {
            for (int b = 0; b < 100; b++) {
                check(Integer.toString(a), Integer.toString(b), Integer.toString(a + b));
                count++;
            }
        }
        System.out.println(count + " tests passed");
    }

    private static ListNode fromDecimal(String written) {
        ListNode head = null;
        for (int i = 0; i < written.length(); i++) {
            head = new ListNode(written.charAt(i) - '0', head);
        }
        return head;
    }

    private static void check(String left, String right, String expected) {
        ListNode answer = new Solution().addTwoNumbers(fromDecimal(left), fromDecimal(right));
        for (int i = expected.length() - 1; i >= 0; i--) {
            if (answer == null || answer.val != expected.charAt(i) - '0') {
                throw new AssertionError(left + " + " + right + " should be " + expected
                        + " (wrong or missing digit at written position " + i + ")");
            }
            answer = answer.next;
        }
        if (answer != null) {
            throw new AssertionError("Unexpected extra node for " + left + " + " + right);
        }
    }
}
