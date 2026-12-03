class Solution {
    public int maxSatisfied(int[] customers, int[] grumpy, int minutes) {
        int max = 0,sum = 0;
        for(int i = 0 ; i < customers.length; i++){
            if(grumpy[i] == 0){
                sum += customers[i];
                customers[i] = 0;
            }
        }
        for(int i = 0 ; i <= customers.length - minutes; i++){
            int currMax = 0;
            for(int j = i ; j < i+minutes ; j++){
                currMax += customers[j];
                max = Math.max(max, currMax);
            }
        }
        sum += max;
        return sum;
    }
}