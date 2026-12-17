class Solution {
    public int absDifference(int[] nums, int k) {
        int n = nums.length;
       
        Arrays.sort(nums);
        int largestSum = 0;
        int smallestSum = 0;
        // for(int i=0;i<k;i++) {
        //     smallestSum +=nums[i];
        // }
        // for(int i=n-1;i>=n-k;i--) {
        //     largestSum += nums[i];
        // }
        for(int i = 0 ;i < k; i++) {
            smallestSum += nums[i];
            largestSum += nums[n-i-1];
        }

        return Math.abs(largestSum - smallestSum);
    }
}