class Solution {
    public int maximumNumberOfStringPairs(String[] words) {
        int n = words.length;
        HashSet<String> set = new HashSet<>();
        for(String w : words) {
            set.add(w);
        }
        int count = 0;
        for(String w1 : words) {
            String s1 = reverse(w1);
            if(set.contains(s1) && !s1.equals(w1)) {
                count++;
                set.remove(s1);
                set.remove(w1);
            }
        }
        return count;
        
    }

    private String reverse(String s) {
        char c[] = s.toCharArray();
        int left = 0;
        int right = c.length-1;
        while(left < right) {
            char temp = c[left];
            c[left] = c[right];
            c[right] = temp;
            left++;
            right--;
        }
        return new String(c);
    }
}