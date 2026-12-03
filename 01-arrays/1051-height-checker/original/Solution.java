class Solution 
{
    public void merge(int[] arrayToBeMerge, int leftSide,int midPoint, int rightSide)
    {
        int leftArraySize = midPoint - leftSide + 1;
        int rightArraySize = rightSide - midPoint;
        int leftStore[]  = new int[leftArraySize];
        int rightStore[] = new int[rightArraySize];
        
        for(int i = 0 ; i < leftArraySize ; i += 1)
        {
            leftStore[i] = arrayToBeMerge[leftSide + i];
        }
        for(int i = 0 ; i < rightArraySize ; i += 1)
        {
            rightStore[i] = arrayToBeMerge[midPoint + 1 + i];
        }
        
        int i = 0, j = 0, startingOfOrginalArray = leftSide;
        while(i < leftArraySize && j < rightArraySize)
        {
            if(leftStore[i] <= rightStore[j])
            {
                arrayToBeMerge[startingOfOrginalArray] = leftStore[i];
                i += 1;
                startingOfOrginalArray += 1;
            }
            else
            {
                arrayToBeMerge[startingOfOrginalArray] = rightStore[j];
                j += 1;
                startingOfOrginalArray += 1;
            }
            
        }
        
        while(i < leftArraySize)
        {
            arrayToBeMerge[startingOfOrginalArray] = leftStore[i];
            i += 1;
            startingOfOrginalArray += 1;
        }
        
        while(j < rightArraySize)
        {
            arrayToBeMerge[startingOfOrginalArray] = rightStore[j];
            j += 1;
            startingOfOrginalArray += 1;
        }
        
    }
    public void mergeSort(int[] arrayToBeMerge, int leftSide, int rightSide)
    {
        if(leftSide < rightSide)
        {
            int midPoint = (leftSide + rightSide) / 2;
            mergeSort(arrayToBeMerge, leftSide, midPoint);
            mergeSort(arrayToBeMerge, midPoint + 1, rightSide);
            merge(arrayToBeMerge, leftSide, midPoint, rightSide);
        }
    }
    public int heightChecker(int[] heights) 
    {
        int arrayToBeMerge[] = heights.clone();
        int output = 0;
        
        mergeSort(arrayToBeMerge, 0, arrayToBeMerge.length - 1);
        for(int i = 0 ; i < heights.length ; i += 1)
        {
            if(arrayToBeMerge[i] != heights[i])
            {
                output++;
            }
        }
        return output;
    }
}