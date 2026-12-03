import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;

class Test {
    public static void main(String[] args) {
        // The archived submission copies values. It can pass value checks,
        // while the educational variants must also splice the input nodes.
        boolean requireReuse = !args[0].equals("original");
        check(new int[]{1,2,4}, new int[]{1,3,4}, new int[]{1,1,2,3,4,4}, requireReuse);
        check(new int[]{}, new int[]{}, new int[]{}, requireReuse);
        check(new int[]{}, new int[]{0}, new int[]{0}, requireReuse);
        check(new int[]{-3,-1}, new int[]{0,2}, new int[]{-3,-1,0,2}, requireReuse);
        check(new int[]{2,2}, new int[]{2}, new int[]{2,2,2}, requireReuse);

        List<int[]> small = new ArrayList<>();
        for (int length = 0; length <= 4; length++) {
            generate(small, new int[length], 0, -1);
        }
        int count = 5;
        for (int[] first : small) {
            for (int[] second : small) {
                int[] expected = Arrays.copyOf(first, first.length + second.length);
                System.arraycopy(second, 0, expected, first.length, second.length);
                Arrays.sort(expected);
                check(first, second, expected, requireReuse);
                count++;
            }
        }
        System.out.println(count + " tests passed (" + (requireReuse ? "values and node identity" : "values") + ")");
    }

    private static void generate(List<int[]> all, int[] values, int index, int minimum) {
        if (index == values.length) {
            all.add(values.clone());
            return;
        }
        for (int value = minimum; value <= 1; value++) {
            values[index] = value;
            generate(all, values, index + 1, value);
        }
    }

    private static ListNode build(int[] values, Set<ListNode> inputs) {
        ListNode head = null;
        for (int i = values.length - 1; i >= 0; i--) {
            head = new ListNode(values[i], head);
            inputs.add(head);
        }
        return head;
    }

    private static void check(int[] first, int[] second, int[] expected, boolean requireReuse) {
        Set<ListNode> inputs = Collections.newSetFromMap(new IdentityHashMap<>());
        ListNode actual = new Solution().mergeTwoLists(build(first, inputs), build(second, inputs));
        for (int value : expected) {
            if (actual == null || actual.val != value) {
                throw new AssertionError("Wrong merged sequence for " + Arrays.toString(first)
                        + " and " + Arrays.toString(second));
            }
            if (requireReuse && !inputs.remove(actual)) {
                throw new AssertionError("A returned node was not one of the remaining input nodes");
            }
            actual = actual.next;
        }
        if (actual != null) {
            throw new AssertionError("Merged result contains extra nodes or a cycle");
        }
    }
}
