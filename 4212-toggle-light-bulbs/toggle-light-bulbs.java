class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int n = bulbs.size();
        List<Integer> ans = new ArrayList<>();
        HashMap<Integer,Boolean> map = new HashMap<>();
        HashSet<Integer> set = new HashSet<>();
        for(int i = 0; i < n; i++) {
            map.put(bulbs.get(i),false);
        }
        for(int i = 0; i < n; i++) {
            map.put(bulbs.get(i), !map.get(bulbs.get(i)));
        }
        for(int i = 0; i< n; i++) {
            if(map.get(bulbs.get(i)) == true) {
                set.add(bulbs.get(i));
            }
        }
        for(int s : set) {
            ans.add(s);
        }
        Collections.sort(ans);
        return ans;
    }
}