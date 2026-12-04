class Solution {
    public boolean judgeCircle(String moves) {
        int x = 0, y = 0;
        for (int i = 0; i < moves.length(); i++) {
            // Only one coordinate changes for each step.
            switch (moves.charAt(i)) {
                case 'L' -> x--;
                case 'R' -> x++;
                case 'U' -> y++;
                case 'D' -> y--;
                default -> throw new IllegalArgumentException("Unknown move");
            }
        }
        return x == 0 && y == 0;
    }
}
