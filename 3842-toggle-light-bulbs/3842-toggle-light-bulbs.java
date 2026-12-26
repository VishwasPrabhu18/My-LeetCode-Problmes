class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Set<Integer> res = new HashSet<>();

        for (int bulb : bulbs) {
            if (!res.add(bulb)) {
                res.remove(bulb);
            }
        }

        List<Integer> ans = new ArrayList<>(res);
        Collections.sort(ans);

        return ans;
    }
}