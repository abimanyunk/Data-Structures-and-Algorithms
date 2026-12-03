class Solution {
    public boolean judgeCircle(String moves) {
        int x = 0, y = 0;
        for (char co : moves.toCharArray()){
            if (co == 'R') x++;
            else if (co == 'L') x--;
            else if (co == 'U') y++;
            else if (co == 'D') y--;
        }
        return (x == 0 && y == 0);
    }
}