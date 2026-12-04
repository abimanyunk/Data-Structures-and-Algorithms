class Solution {
    public boolean judgeCircle(String moves) {
        return count(moves, 'L') == count(moves, 'R')
                && count(moves, 'U') == count(moves, 'D');
    }
    private int count(String moves, char direction) {
        int result = 0;
        // Count just one direction in this pass.
        for (int i = 0; i < moves.length(); i++) if (moves.charAt(i) == direction) result++;
        return result;
    }
}
