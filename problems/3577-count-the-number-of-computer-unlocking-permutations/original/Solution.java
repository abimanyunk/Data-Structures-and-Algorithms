class Solution {
    public int countPermutations(int[] complexity) {
        for (int i = 1 ; i < complexity.length ; i += 1){
            if (complexity[i] <= complexity[0])
                return 0;
        }
        long fact = 1;
        for (int i = 2 ; i < complexity.length ; i += 1){
            fact = (fact * i) % 1_000_000_007;
        }        
        return (int) fact;
    }
}