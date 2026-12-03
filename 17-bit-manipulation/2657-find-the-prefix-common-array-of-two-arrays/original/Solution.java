class Solution {
    public int[] findThePrefixCommonArray(int[] A, int[] B) {
        int size = A.length;
        int frequencyArray[] = new int[size + 1];
        int outputArray[] = new int[size];
        int count = 0;

        for(int i = 0 ; i < size ; i += 1){
            frequencyArray[A[i]] += 1;
            if(frequencyArray[A[i]] == 2){
                count += 1;
            }
            frequencyArray[B[i]] += 1;
            if(frequencyArray[B[i]] == 2){
                count += 1;
            }
            outputArray[i] = count;
        }
        return outputArray;
    }
}