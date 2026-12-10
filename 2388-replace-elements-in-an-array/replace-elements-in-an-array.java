class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        int m = operations.length;
        int a[] = new int[n];
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i = 0; i < n; i++) {
            a[i] = nums[i];
            map.put(nums[i],i);
        }
        for(int i = 0 ;i < m; i++) {
            if(map.containsKey(operations[i][0])) {
                //int idx = map.get(operations[i][0]);
                a[map.get(operations[i][0])] = operations[i][1];
               // map.remove(operations[0]);
                map.put(operations[i][1] ,map.get(operations[i][0]));
                //map.put(operations[i][1] , idx);
            }
        }   
        return a;
    }
}