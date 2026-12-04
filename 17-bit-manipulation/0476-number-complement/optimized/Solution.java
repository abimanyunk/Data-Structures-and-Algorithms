class Solution {
    public int findComplement(int num) {
        int topBit = Integer.highestOneBit(num);
        // topBit - 1 sets all positions below topBit.
        int mask = topBit | (topBit - 1);
        return num ^ mask;
    }
}
