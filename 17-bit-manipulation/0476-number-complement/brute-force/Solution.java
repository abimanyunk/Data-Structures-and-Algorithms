class Solution {
    public int findComplement(int num) {
        String binary = Integer.toBinaryString(num);
        StringBuilder flipped = new StringBuilder(binary.length());
        for (int i = 0; i < binary.length(); i++) {
            // Text conversion omits all leading zeros.
            flipped.append(binary.charAt(i) == '1' ? '0' : '1');
        }
        return Integer.parseInt(flipped.toString(), 2);
    }
}
