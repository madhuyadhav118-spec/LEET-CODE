class Solution {
    public String greatestLetter(String s) {

        HashSet<Character> set = new HashSet<>();
        for(char ch : s.toCharArray()) {
            set.add(ch);
        }
        
        for(char c = 'Z' ; c >= 'A' ; c--) {
            if(set.contains(c) && set.contains(Character.toLowerCase(c))) {
               
                return String.valueOf(c);
            }
        }
        return "";
    }
}