class Solution {
    public long maxProduct(int[] nums) {
        long max1 = 0;
        long max2 = 0;
        for(int n : nums) {
            long ab = Math.abs((long)n);
            if(ab > max1) {
                max2 = max1;
                max1 = ab;
            }else if(ab > max2) {
                max2 = ab;
            }
        }
        return max1*max2*100000L;
    }
}