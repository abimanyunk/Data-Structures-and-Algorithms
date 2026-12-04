import java.util.*;

class Test {
    public static void main(String[] args) {
        check(List.of("cat","bat","rat"), "the cattle was rattled by the battery", "the cat was rat by the bat");
        check(List.of("a","aa","aaa"), "aaaa bb aa", "a bb a");
        check(List.of("abc"), "ab abc zabc", "ab abc zabc");
        check(List.of("an","another","ant"), "another anthem ant", "an an an");
        check(List.of("x"), "word", "word");
        System.out.println("5 fixed cases passed");
    }

    private static void check(List<String> dictionary, String sentence, String expected) {
        Object actual = new Solution().replaceWords(dictionary, sentence);
        if (!Objects.deepEquals(actual, expected)) {
            throw new AssertionError(Arrays.deepToString(new Object[]{actual})
                    + " != " + Arrays.deepToString(new Object[]{expected}));
        }
    }
}
