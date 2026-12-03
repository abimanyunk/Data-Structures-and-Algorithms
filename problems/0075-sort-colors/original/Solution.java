class Solution {
    
    public void merge(int arr[], int left, int midPoint, int right)
    {
        int leftSize = midPoint - left + 1;
        int rightSize = right - midPoint;
        int leftArray[] = new int[leftSize];
        int rightArray[] = new int[rightSize];
        
        for(int i = 0 ; i < leftSize ; i += 1)
        {
            leftArray[i] = arr[left + i];
        }
        for(int i = 0 ; i < rightSize ; i += 1)
        {
            rightArray[i] = arr[midPoint + 1 + i];
        }
        int i = 0, j = 0, k = left;
        
        while(i < leftSize && j < rightSize)
        {
            if(leftArray[i] <= rightArray[j])
            {
                arr[k] = leftArray[i];
                i += 1;
            }
            else
            {
                arr[k] = rightArray[j];
                j += 1;
            }
            k += 1;
        }
        while(i < leftSize)
        {
            arr[k] = leftArray[i];
            i++;
            k++;
        }
        while(j < rightSize)
        {
            arr[k] = rightArray[j];
            j++;
            k++;
        }
    }
    public void mergeSort(int[] arr, int left, int right)
    {
        if(left < right)
        {
            int midPoint = (left + right) / 2;
            mergeSort(arr, left, midPoint);
            mergeSort(arr, midPoint + 1, right);
            merge(arr, left, midPoint, right);
        }
    }
    public void sortColors(int[] nums) {
        mergeSort(nums,0,nums.length-1);
    }
}