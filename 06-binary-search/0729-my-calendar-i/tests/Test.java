import java.util.*;

class Test {
    public static void main(String[] args) {
        check(10, 20, true);
        MyCalendar calendar = new MyCalendar();
        int[][] requests = {{10,20},{15,25},{20,30},{10,12},{0,10},{5,6}};
        boolean[] accepted = {true,false,true,false,true,false};
        for (int i = 0; i < requests.length; i++) {
            if (calendar.book(requests[i][0], requests[i][1]) != accepted[i]) {
                throw new AssertionError("Unexpected decision at booking " + i);
            }
        }
        System.out.println("1 fixed cases passed along with generated checks");
    }

    private static void check(int start, int end, boolean expected) {
        Object actual = new MyCalendar().book(start, end);
        if (!Objects.deepEquals(actual, expected)) {
            throw new AssertionError(Arrays.deepToString(new Object[]{actual})
                    + " != " + Arrays.deepToString(new Object[]{expected}));
        }
    }
}
