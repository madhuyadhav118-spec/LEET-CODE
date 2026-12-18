class Solution {
    public int countSymmetricIntegers(int low, int high) {
        int count = 0;
        for(int i = low ; i <= high; i++) {
            String s = Integer.toString(i);
            int n = s.length();
            if(n % 2 == 0) {
                int leftSum = 0;
                int rightSum = 0;
                for(int j = 0; j< n/2;j++) {
                    leftSum = leftSum +(s.charAt(j)-'0');
                    rightSum = rightSum +(s.charAt(n-j-1) - '0');
                }
                if(leftSum == rightSum) {
                    count++;
                }
            }
        }
        return count;
    }
}