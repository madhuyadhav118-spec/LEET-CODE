class Solution {
    public int countKeyChanges(String s) {
        int count = 0;
        int n = s.length();
        String s1 = s.toLowerCase();
        for(int i = 0 ; i < n-1; i++) {
            if(s1.charAt(i) != s1.charAt(i+1)) {
               count++;
            }
        }
        return count;
    }
}