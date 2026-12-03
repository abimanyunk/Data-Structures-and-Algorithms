class Solution {
    public int minLength(String s) {
        while(true){
            if(s.contains("AB") || s.contains("CD")){
                s = s.replace("AB","");
                s = s.replace("CD","");
            }
            else{
                return s.length();
            }
            
        }
        // return 0;
    }
}