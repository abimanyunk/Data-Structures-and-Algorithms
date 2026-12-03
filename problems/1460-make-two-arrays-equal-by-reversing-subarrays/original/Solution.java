class Solution {
    public boolean canBeEqual(int[] target, int[] arr) {
        int sizeArray1[] = new int[1001];
        int sizeArray2[] = new int[1001];
        for(int i = 0 ; i < target.length ; i++){
            sizeArray1[target[i]]++;
            sizeArray2[arr[i]]++;
        }
        return Arrays.equals(sizeArray1,sizeArray2);
    }
}