class Solution {
    public int minMovesToSeat(int[] seats, int[] students) {
        Arrays.sort(seats);
        Arrays.sort(students);
        int output = 0;
        for(int i = 0 ; i < students.length ; i += 1)
        {
            output += Math.abs(seats[i] - students[i]);
        }
        return output;
    }
}