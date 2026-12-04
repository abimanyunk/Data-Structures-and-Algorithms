import java.util.List;

class Solution {
    public int findMinDifference(List<String> timePoints) {
        int[] minutes = new int[timePoints.size()];
        for (int i = 0; i < minutes.length; i++) minutes[i] = parse(timePoints.get(i));
        int best = 1440;
        for (int i = 0; i < minutes.length; i++) {
            for (int j = i + 1; j < minutes.length; j++) {
                int direct = Math.abs(minutes[i] - minutes[j]);
                // The other direction uses the rest of the daily circle.
                best = Math.min(best, Math.min(direct, 1440 - direct));
            }
        }
        return best;
    }
    private int parse(String time) {
        return 60 * Integer.parseInt(time.substring(0, 2)) + Integer.parseInt(time.substring(3));
    }
}
