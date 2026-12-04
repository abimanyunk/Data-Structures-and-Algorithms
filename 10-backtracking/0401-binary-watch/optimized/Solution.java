import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<String> readBinaryWatch(int turnedOn) {
        List<String> result = new ArrayList<>();
        choose(0, turnedOn, 0, 0, result);
        return result;
    }
    private void choose(int start, int remaining, int hour, int minute, List<String> result) {
        if (hour >= 12 || minute >= 60 || remaining > 10 - start) return;
        if (remaining == 0) {
            result.add(hour + ":" + (minute < 10 ? "0" : "") + minute);
            return;
        }
        // Positions 0–3 belong to hours, and 4–9 to minutes.
        for (int led = start; led <= 10 - remaining; led++) {
            if (led < 4) choose(led + 1, remaining - 1, hour + (1 << led), minute, result);
            else choose(led + 1, remaining - 1, hour, minute + (1 << (led - 4)), result);
        }
    }
}
