import java.util.*;

class Test {
    public static void main(String[] args) {
        check(new Node(1, List.of(new Node(3, List.of(new Node(5, List.of()),new Node(6, List.of()))),new Node(2, List.of()),new Node(4, List.of()))), List.of(5,6,3,2,4,1));
        check(null, List.of());
        check(new Node(7, List.of()), List.of(7));
        check(new Node(9, List.of(new Node(8, List.of(new Node(7, List.of(new Node(6, List.of()))))))), List.of(6,7,8,9));
        check(new Node(1, List.of(new Node(2, List.of()),new Node(3, List.of(new Node(4, List.of()))),new Node(5, List.of(new Node(6, List.of()),new Node(7, List.of()))))), List.of(2,4,3,6,7,5,1));
        System.out.println("5 fixed cases passed");
    }

    private static void check(Node root, List<Integer> expected) {
        Object actual = new Solution().postorder(root);
        if (!Objects.deepEquals(actual, expected)) {
            throw new AssertionError(Arrays.deepToString(new Object[]{actual})
                    + " != " + Arrays.deepToString(new Object[]{expected}));
        }
    }
}
