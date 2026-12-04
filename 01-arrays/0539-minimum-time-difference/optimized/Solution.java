import java.util.List;

class Solution {
    public int findMinDifference(List<String> timePoints) {
        boolean[] seen = new boolean[1440];
        for (String time : timePoints) {
            int minute = 60 * Integer.parseInt(time.substring(0, 2)) + Integer.parseInt(time.substring(3));
            if (seen[minute]) return 0;
            seen[minute] = true;
        }
        int first = -1, previous = -1, best = 1440;
        for (int minute = 0; minute < seen.length; minute++) {
            if (!seen[minute]) continue;
            if (first < 0) first = minute;
            if (previous >= 0) best = Math.min(best, minute - previous);
            previous = minute;
        }
        // Close the circle from the last time through midnight to the first.
        return Math.min(best, 1440 - previous + first);
    }
}
