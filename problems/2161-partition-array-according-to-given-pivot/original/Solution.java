class Solution {
    public int[] pivotArray(int[] nums, int pivot) {
        int size = nums.length;
        int leftArray[] = new int[size];
        int rightArray[] = new int[size];
        int result[] = new int[size];

        int left = 0, right = 0, pivotElement = 0;

        for(int num : nums){
            if(num < pivot){
                leftArray[left++] = num;
            }
            else if(num == pivot){
                pivotElement++;
            }
            else{
                rightArray[right++] = num;
            }
        }

        int index = 0;
        for(int a = 0; a < left; a++) result[index++] = leftArray[a];
        for(int a = 0; a < pivotElement; a++) result[index++] = pivot;
        for(int a = 0; a < right; a++) result[index++] = rightArray[a];

        return result;
    }
}