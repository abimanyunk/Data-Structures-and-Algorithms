class Solution {
    public int tupleSameProduct(int[] nums) {
        HashMap<Integer, Integer> productCount = new HashMap<>(); // Assign the 2D Array to store the pair of arrays
        int output = 0;
        for(int i = 0 ; i < nums.length ; i += 1){
            for(int j = i+1 ; j < nums.length ; j += 1){
                    int product = nums[i] * nums[j];  
                    output += 8 * productCount.getOrDefault(product, 0);
                    productCount.put(product,productCount.getOrDefault(product, 0) + 1); 
            }
        }
    return output;
    }
}