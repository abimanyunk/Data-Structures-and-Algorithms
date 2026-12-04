import java.util.*;

class Test {
    public static void main(String[] args) {
        check(10, 20, true);
        MyCalendarTwo calendar = new MyCalendarTwo();
        int[][] requests = {{10,20},{50,60},{10,40},{5,15},{5,10},{25,55}};
        boolean[] accepted = {true,true,true,false,true,true};
        for (int i = 0; i < requests.length; i++) {
            if (calendar.book(requests[i][0], requests[i][1]) != accepted[i]) {
                throw new AssertionError("Unexpected decision at booking " + i);
            }
        }
        Random random = new Random(731);
        for (int trial = 0; trial < 60; trial++) {
            MyCalendarTwo generated = new MyCalendarTwo();
            int[] coverage = new int[30];
            for (int step = 0; step < 70; step++) {
                int start = random.nextInt(30);
                int end = start + 1 + random.nextInt(30 - start);
                boolean allowed = true;
                for (int t = start; t < end; t++) if (coverage[t] == 2) allowed = false;
                if (generated.book(start, end) != allowed) throw new AssertionError("Coverage mismatch");
                if (allowed) for (int t = start; t < end; t++) coverage[t]++;
            }
        }
        MyCalendarTwo edges = new MyCalendarTwo();
        if (!edges.book(0, 1_000_000_000) || !edges.book(999_999_999, 1_000_000_000)
                || edges.book(999_999_999, 1_000_000_000) || !edges.book(0, 1)) {
            throw new AssertionError("Boundary or rollback mismatch");
        }
        System.out.println("1 fixed cases passed along with generated checks");
    }

    private static void check(int start, int end, boolean expected) {
        Object actual = new MyCalendarTwo().book(start, end);
        if (!Objects.deepEquals(actual, expected)) {
            throw new AssertionError(Arrays.deepToString(new Object[]{actual})
                    + " != " + Arrays.deepToString(new Object[]{expected}));
        }
    }
}
