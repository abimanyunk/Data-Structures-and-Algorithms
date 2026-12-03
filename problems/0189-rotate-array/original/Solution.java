class Solution {
    public void rotate(int[] nums, int k) {
        int arr[] = new int[k];
        int l = 1;
        if(nums.length > k){
            for(int i = nums.length-1,j = k-1; i >= 0 ; i--,j--){
                if(j >= 0){
                    arr[j] = nums[i];
                    System.out.println("nums[i] --> "+ nums[i]);
                }
                else{
                    nums[nums.length - l++] = nums[i];
                }
            }
            for(int i = 0 ; i < k; i++){
                nums[i] = arr[i];
            }
        }
        else{
            int sizeOfNums = nums.length;
            for(int i = 0 ; i < k ; i += 1)
            {
                int lastValue = nums[sizeOfNums - 1];
                for(int j = sizeOfNums - 1 ; j >= 1 ; j--){
                    nums[j] = nums[j-1];
                }
                nums[0] = lastValue;
            }
        }
    }
}

// class Solution {
//     public void rotate(int[] nums, int k) {
        // int sizeOfNums = nums.length;
        // for(int i = 0 ; i < k ; i += 1)
        // {
        //     int lastValue = nums[sizeOfNums - 1];
        //     for(int j = sizeOfNums - 1 ; j >= 1 ; j--){
        //         nums[j] = nums[j-1];
        //     }
        //     nums[0] = lastValue;
        // }
//     }
// }