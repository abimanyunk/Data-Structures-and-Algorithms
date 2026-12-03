class Solution {
    public int countSymmetricIntegers(int low, int high) {
        int count = 0;
        for (int i = low ; i <= high ; i += 1){
            String num = Integer.toString(i);
            int len = num.length();

            if(len % 2 != 0)
                continue;
            int leftSum = 0;
            int rightSum = 0;
            int half = len / 2;

            for(int j = 0 ; j < half ; j += 1){
                leftSum += num.charAt(j) - '0'; 
            }
            for(int j = half ; j < len ; j += 1){
                rightSum += num.charAt(j) - '0';
            }

            if(leftSum == rightSum){
                count += 1;
            }
            
        }
        return count;
    }
}