class Solution {
    public String reverseWords(String str) {
        // str = str.trim();
        String arr[] = str.split(" ");
        String output = arr[arr.length-1];
        for(int i = arr.length - 2;i >= 0;i--)
        {
            if(arr[i] != "")
                output += " "+arr[i];
        }
	    return output;
    }
}