class Solution {
    public int minimumPushes(String word) {
        int frequency[] = new int[26]; 
        int output = 0;
        for(char c : word.toCharArray() ){
            frequency[c - 'a']++;
        }

        Arrays.sort(frequency);
        
        int sortedArray[] = new int[26];
        for(int i = 0,j = 26 ; i < 26 ; i++){
            sortedArray[i] = frequency[--j];
        }

        for(int i = 0 ; i < 26; i += 1){
            if(sortedArray[i] != 0){
                output += (i / 8 + 1) * sortedArray[i];
            }
        }
        return output;
    }
}