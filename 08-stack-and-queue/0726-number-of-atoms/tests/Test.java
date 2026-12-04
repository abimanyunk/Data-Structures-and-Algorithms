import java.util.*;

class Test {
    public static void main(String[] args) {
        check("H2O", "H2O");
        check("Mg(OH)2", "H2MgO2");
        check("K4(ON(SO3)2)2", "K4N2O14S4");
        check("Be32", "Be32");
        check("(H2)10H", "H21");
        System.out.println("5 fixed cases passed");
    }

    private static void check(String formula, String expected) {
        Object actual = new Solution().countOfAtoms(formula);
        if (!Objects.deepEquals(actual, expected)) {
            throw new AssertionError(Arrays.deepToString(new Object[]{actual})
                    + " != " + Arrays.deepToString(new Object[]{expected}));
        }
    }
}
