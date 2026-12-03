class Solution {
    public int[] factor(int val){
        int factor_count = 0;
        int counted_factor = 0;

        for (int i = 1 ; i * i <= val ; i++){
            if(val % i == 0){
                if(i == val / i){
                    factor_count += 1;
                    counted_factor += i;
                } else {
                    factor_count += 2;
                    counted_factor += i + (val / i);
                }
            }
        }
        return new int[] {factor_count, counted_factor};
    }
    public int sumFourDivisors(int[] nums) {
        int factor_count = 0;
        // System.out.println(factor(nums[0])[1]);
        
        for(int i = 0 ; i < nums.length ; i += 1){
            int[] result = factor(nums[i]);
            if(result[0] == 4){
                factor_count += result[1];
            }
        }
        return factor_count;
    }
}