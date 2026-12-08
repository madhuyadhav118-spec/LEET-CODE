class Solution {
    public int maximumValue(String[] strs) {
        int maxLen = 0;
        for(String word : strs) {
            if(word.matches("[0-9]+")) {
                maxLen = Math.max(maxLen,Integer.parseInt(word));
            }else{
               
                maxLen = Math.max(maxLen,word.length());
            }
        }
        return maxLen;
    }
}